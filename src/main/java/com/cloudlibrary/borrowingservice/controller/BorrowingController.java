package com.cloudlibrary.borrowingservice.controller;

import com.cloudlibrary.borrowingservice.dto.BorrowingDTO;
import com.cloudlibrary.borrowingservice.service.BorrowingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/borrowings")
public class BorrowingController {

    private final BorrowingService borrowingService;

    public BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }

    @GetMapping
    public ResponseEntity<List<BorrowingDTO>> getAllBorrowings() {
        return ResponseEntity.ok(borrowingService.getAllBorrowings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowingDTO> getBorrowingById(@PathVariable String id) {
        return ResponseEntity.ok(borrowingService.getBorrowingById(id));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<BorrowingDTO>> getBorrowingsByMember(@PathVariable Long memberId) {
        return ResponseEntity.ok(borrowingService.getBorrowingsByMember(memberId));
    }

    @PostMapping
    public ResponseEntity<BorrowingDTO> borrowBook(@RequestBody BorrowingDTO dto) {
        BorrowingDTO created = borrowingService.borrowBook(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<BorrowingDTO> returnBook(@PathVariable String id) {
        return ResponseEntity.ok(borrowingService.returnBook(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteBorrowing(@PathVariable String id) {
        borrowingService.deleteBorrowing(id);
        return ResponseEntity.ok(Map.of("message", "Borrowing record deleted successfully"));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "borrowing-service"));
    }
}
