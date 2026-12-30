package com.crudlabs.employeesphere.api;

import com.crudlabs.employeesphere.domain.LeaveRequest;
import com.crudlabs.employeesphere.repo.LeaveRequestRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {
    private final LeaveRequestRepository repository;

    public LeaveRequestController(LeaveRequestRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<LeaveRequest> list(@RequestParam(defaultValue = "20") int limit, @RequestParam(defaultValue = "0") int offset) {
        int page = offset / Math.max(limit, 1);
        return repository.findAll(PageRequest.of(page, Math.min(Math.max(limit, 1), 100))).getContent();
    }

    @GetMapping("/{id}")
    public LeaveRequest get(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("leave request not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LeaveRequest create(@Valid @RequestBody LeaveRequest body) {
        return repository.save(body);
    }

    @PutMapping("/{id}")
    public LeaveRequest update(@PathVariable Long id, @Valid @RequestBody LeaveRequest body) {
        LeaveRequest current = get(id);
        current.setEmployeeId(body.getEmployeeId());
        current.setStartDate(body.getStartDate());
        current.setEndDate(body.getEndDate());
        current.setStatus(body.getStatus());
        current.setReason(body.getReason());
        return repository.save(current);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("leave request not found");
        }
        repository.deleteById(id);
    }
}
