package com.cloudlibrary.borrowingservice.repository;

import com.cloudlibrary.borrowingservice.entity.Borrowing;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowingRepository extends MongoRepository<Borrowing, String> {
    List<Borrowing> findByMemberId(Long memberId);
    List<Borrowing> findByBookId(String bookId);
    List<Borrowing> findByStatus(String status);
    List<Borrowing> findByMemberIdAndStatus(Long memberId, String status);
}
