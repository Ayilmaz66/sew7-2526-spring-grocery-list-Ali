package at.ac.tgm.controller;

import at.ac.tgm.dto.GroceryItemDto;import at.ac.tgm.service.GroceryListService;import at.ac.tgm.service.GroceryListServiceMock;import jakarta.validation.Valid;import org.springframework.beans.factory.annotation.Autowired;import org.springframework.http.HttpEntity;import org.springframework.http.HttpStatus;import org.springframework.http.HttpStatusCode;import org.springframework.http.ResponseEntity;import org.springframework.web.bind.MethodArgumentNotValidException;import org.springframework.web.bind.annotation.*;import java.util.LinkedList;import java.util.List;import java.util.NoSuchElementException;import java.util.Optional;

@RestController
public class GroceryListController {

    private final GroceryListService gl;

    @Autowired
    public GroceryListController(GroceryListService gl){
        this.gl = gl;
    }

    @GetMapping(value = "/api/grocery", produces = "application/json")
    public ResponseEntity<List<GroceryItemDto>> getAllGroceries(){
        List<GroceryItemDto> temp = this.gl.getGroceryItems();
        if(temp.isEmpty())
            return ResponseEntity.noContent().build();
        else
            return ResponseEntity.ok(temp);
    }

    @PutMapping(value = "/api/grocery", produces = "application/json")
    public ResponseEntity<?> putGroceryItem(@RequestBody @Valid GroceryItemDto item){
        if(item.getId() == null)
            return ResponseEntity.badRequest().body("id must not be null");

        item.correctErrors();
        gl.updateGroceryItem(item);
        return ResponseEntity.ok(item);
    }

    @PostMapping(value = "/api/grocery", produces = "application/json")
    public ResponseEntity<?> postGroceryItem(@RequestBody @Valid GroceryItemDto item){
        if(item.getId() != null)
            return ResponseEntity.badRequest().body("id must be null");
        item.correctErrors();
        item = gl.createGroceryItem(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    @DeleteMapping(value = {"/api/grocery", "/api/grocery/{id}"}, produces = "application/json")
    public ResponseEntity<String> deleteGroceryItem(@PathVariable(required = false) Long id){
        gl.deleteGroceryItem(id);
        //String msg = (id == null) ? "Alle Items wurden gelöscht" : "Item " + id + " wurde gelöscht";
        return ResponseEntity.ok().build(); // void zurückgeben weil basis immer 200?
    }

    @GetMapping(value = "/api/grocery/{id}", produces = "application/json")
    public ResponseEntity<GroceryItemDto> getSingleGrocery(@PathVariable Long id){
        return ResponseEntity.of(gl.getGroceryItem(id));
    }

    @PatchMapping(value = "/api/grocery/{id}", produces = "application/json")
    public ResponseEntity<GroceryItemDto> patchUpdateCollected(@PathVariable Long id, @RequestParam Boolean collected){
        GroceryItemDto temp = gl.patchGroceryItem(id, collected);
        return ResponseEntity.ok(temp);
    }
}
