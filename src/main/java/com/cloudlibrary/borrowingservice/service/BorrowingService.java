package com.cloudlibrary.borrowingservice.service;

import com.cloudlibrary.borrowingservice.dto.BorrowingDTO;
import com.cloudlibrary.borrowingservice.entity.Borrowing;
import com.cloudlibrary.borrowingservice.repository.BorrowingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowingService {

    private final BorrowingRepository borrowingRepository;

    public BorrowingService(BorrowingRepository borrowingRepository) {
        this.borrowingRepository = borrowingRepository;
    }

    public List<BorrowingDTO> getAllBorrowings() {
        return borrowingRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public BorrowingDTO getBorrowingById(String id) {
        Borrowing borrowing = borrowingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Borrowing not found with id: " + id));
        return toDTO(borrowing);
    }

    public List<BorrowingDTO> getBorrowingsByMember(Long memberId) {
        return borrowingRepository.findByMemberId(memberId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public BorrowingDTO borrowBook(BorrowingDTO dto) {
        Borrowing borrowing = new Borrowing(
                dto.getMemberId(),
                dto.getMemberName(),
                dto.getBookId(),
                dto.getBookTitle()
        );
        Borrowing saved = borrowingRepository.save(borrowing);
        return toDTO(saved);
    }

    public BorrowingDTO returnBook(String id) {
        Borrowing borrowing = borrowingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Borrowing not found with id: " + id));

        if ("RETURNED".equals(borrowing.getStatus())) {
            throw new RuntimeException("Book already returned");
        }

        borrowing.setReturnDate(LocalDateTime.now());
        borrowing.setStatus("RETURNED");
        Borrowing updated = borrowingRepository.save(borrowing);
        return toDTO(updated);
    }

    public void deleteBorrowing(String id) {
        if (!borrowingRepository.existsById(id)) {
            throw new RuntimeException("Borrowing not found with id: " + id);
        }
        borrowingRepository.deleteById(id);
    }

    private BorrowingDTO toDTO(Borrowing b) {
        BorrowingDTO dto = new BorrowingDTO();
        dto.setId(b.getId());
        dto.setMemberId(b.getMemberId());
        dto.setMemberName(b.getMemberName());
        dto.setBookId(b.getBookId());
        dto.setBookTitle(b.getBookTitle());
        dto.setBorrowDate(b.getBorrowDate());
        dto.setDueDate(b.getDueDate());
        dto.setReturnDate(b.getReturnDate());
        dto.setStatus(b.getStatus());
        return dto;
    }
}
