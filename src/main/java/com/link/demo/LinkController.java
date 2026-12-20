
package com.link.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/links")
@CrossOrigin
public class LinkController {

    private final SavedLinkRepository repository;

    public LinkController(SavedLinkRepository repository) {
        this.repository = repository;
    }

    // Get all saved links
    @GetMapping
    public List<SavedLink> getAllLinks() {
        return repository.findAll();
    }

    // Save a new link
    @PostMapping
    public SavedLink saveLink(@RequestBody SavedLink link) {
        return repository.save(link);
    }

    // Update an existing link
    @PutMapping("/{id}")
    public SavedLink updateLink(@PathVariable Long id,
                                @RequestBody SavedLink updatedLink) {

        SavedLink link = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Link not found"));

        link.setTitle(updatedLink.getTitle());
        link.setSubtitle(updatedLink.getSubtitle());
        link.setUrl(updatedLink.getUrl());

        return repository.save(link);
    }

    // Delete a link
    @DeleteMapping("/{id}")
    public void deleteLink(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
