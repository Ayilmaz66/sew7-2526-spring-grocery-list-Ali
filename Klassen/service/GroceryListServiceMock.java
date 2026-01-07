package at.ac.tgm.service;

import at.ac.tgm.dto.GroceryItemDto;
import org.springframework.context.annotation.Profile;import org.springframework.context.annotation.Scope;import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Geschäftslogik zur Verwaltung der Produkte einer Einkaufsliste mit gefakter Datenbankspeicherung
 *
 * @author Michael Pointner
 * @version 2025-02-04
 */
@Service
@Profile("mock")
public class GroceryListServiceMock implements GroceryListService {
    private final List<GroceryItemDto> list = new ArrayList<>();
    private Long counter = 16L; // TODO: temp
    
    public GroceryListServiceMock() {
        list.add(new GroceryItemDto(1L, "Apfel", 6, false));
        list.add(new GroceryItemDto(2L, "Weckerl", 3, false));
        list.add(new GroceryItemDto(3L, "Milch", 2, false));
        list.add(new GroceryItemDto(4L, "Joghurt", 2, false));
        list.add(new GroceryItemDto(5L, "Karotten", 4, false));
        list.add(new GroceryItemDto(6L, "Zucchini", 2, false));
        list.add(new GroceryItemDto(7L, "Käse", 1, false));
        list.add(new GroceryItemDto(8L, "Müsli", 1, false));
        list.add(new GroceryItemDto(9L, "Mehl", 1, false));
        list.add(new GroceryItemDto(10L, "Eier", 10, false));
        list.add(new GroceryItemDto(11L, "Honig", 1, false));
        list.add(new GroceryItemDto(12L, "Apfelsaft", 2, false));
        list.add(new GroceryItemDto(13L, "Zucker", 1, false));
        list.add(new GroceryItemDto(14L, "Brokkoli", 1, false));
        list.add(new GroceryItemDto(15L, "Kartoffel", 4, false));
        list.add(new GroceryItemDto(16L, "Butter", 1, false));
    }
    
    @Override
    public GroceryItemDto createGroceryItem(GroceryItemDto product) {
        product.setId(++counter);
        list.add(product);
        return product;
    }
    
    @Override
    public GroceryItemDto updateGroceryItem(GroceryItemDto product) {
        for (int i = 0; i < list.size(); i++) {
            GroceryItemDto item = list.get(i);
            if (Objects.equals(item.getId(), product.getId())) {
                list.set(i, product);
                return product;
            }
        }
        throw new NoSuchElementException("Product with id " + product.getId() + " not found");
    }
    
    @Override
    public GroceryItemDto patchGroceryItem(Long id, boolean collected) {
        for (GroceryItemDto item : list) {
            if (Objects.equals(item.getId(), id)) {
                item.setCollected(collected);
                return item;
            }
        }
        throw new NoSuchElementException("Product with id " + id + " not found");
    }
    
    @Override
    public List<GroceryItemDto> getGroceryItems() {
        return list;
    }
    
    @Override
    public Optional<GroceryItemDto> getGroceryItem(Long id) {
        for (GroceryItemDto item : list) {
            if (Objects.equals(item.getId(), id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }
    
    @Override
    public void deleteGroceryItem(Long id) {
        if (id == null) {
            list.clear();
        } else {
            for (int i = 0; i < list.size(); i++) {
                GroceryItemDto item = list.get(i);
                if (Objects.equals(item.getId(), id)) {
                    list.remove(i);
                    return;
                }
            }
            throw new NoSuchElementException("Product with id " + id + " not found");
        }
    }

}