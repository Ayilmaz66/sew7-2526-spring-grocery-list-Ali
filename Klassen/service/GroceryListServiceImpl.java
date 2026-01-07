package at.ac.tgm.service;

import at.ac.tgm.dto.GroceryItemDto;
import at.ac.tgm.entity.GroceryItemEntity;
import at.ac.tgm.repository.GroceryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;import org.springframework.context.annotation.Profile;import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;import java.util.Optional;

@Service
@Transactional
@Profile({"db", "default"})
public class GroceryListServiceImpl implements GroceryListService {
    private final GroceryItemRepository repo;
    private final GroceryListConverter converter;

    public GroceryListServiceImpl(GroceryItemRepository repo, GroceryListConverter converter) {
        this.repo = repo;
        this.converter = converter;
    }

    @Override
    public List<GroceryItemDto> getGroceryItems() {
        return converter.toDtoList(repo.findAll());
    }

    @Override
    public Optional<GroceryItemDto> getGroceryItem(Long id) {
        return repo.findById(id)
                .map(converter::toDto);
    }

    @Override
    public GroceryItemDto createGroceryItem(GroceryItemDto dto) {
        GroceryItemEntity entity = repo.save(converter.toEntity(dto));
        GroceryItemEntity save = repo.save(entity);
        return converter.toDto(save);
    }

    @Override
    public GroceryItemDto updateGroceryItem(GroceryItemDto dto) {
        /*
                GroceryItemEntity entity = repo.save(converter.toEntity(dto));
                GroceryItemEntity save = repo.save(entity);
                return converter.toDto(save);
         */
         // Irgendwas mit id: weil udpate und post verwenden save, aber wie geht das (create ja ohne id, update mit)
        repo.save(converter.toEntity(dto));
        return dto;
        // ToDo NOCHMAL CHATTI FRAGEN: die sollen alle das dto am ende returnen passt das so?
    }

    @Override
    // @Transactional
    public GroceryItemDto patchGroceryItem(Long id, boolean collected) {
        return repo.findById(id)
                .map(entity -> {
                    entity.setCollected(collected);
                    return repo.save(entity);
                })
                .map(converter::toDto)
                .orElseThrow(() -> new NoSuchElementException("Product with id " + id + " not found"));
    }

    @Override
    public void deleteGroceryItem(Long id) {
        repo.deleteById(id);
    }
    // delete all, or else throw NoSuchElementExc
    // also: if keine id -> delete all : delete(id).orElseThrow(Exc) //wenn id nicht gefunden
}
