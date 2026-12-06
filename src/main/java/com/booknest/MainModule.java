
package com.booknest;

import com.booknest.service.BookService;
import com.booknest.service.MemberService;
import com.booknest.service.BorrowRecordService;

import com.booknest.entity.Book;
import com.booknest.entity.Member;
import com.booknest.entity.BorrowRecord;

import java.util.Scanner;
import java.util.ArrayList;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class MainModule {

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);

        BookService bookService = new BookService();
        MemberService memberService = new MemberService();
        BorrowRecordService borrowRecordService = new BorrowRecordService();

        boolean running = true;

        while (running) {

            System.out.println("\n======= BOOKNEST =======");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Register Member");
            System.out.println("7. View All Members");
            System.out.println("8. Search Member By ID");
            System.out.println("9. Update Member");
            System.out.println("10. Delete Member");
            System.out.println("11. Issue Book");
            System.out.println("12. Return Book");
            System.out.println("13. View Borrowing History");
            System.out.println("14. Exit");
            System.out.println("========================");

            try {
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(scn.nextLine());

                switch (choice) {

                    // 1. ADD BOOK
                    case 1:
                        System.out.print("Enter Book ID: ");
                        int bookId = Integer.parseInt(scn.nextLine());

                        System.out.print("Enter Title: ");
                        String title = scn.nextLine();

                        System.out.print("Enter Author: ");
                        String author = scn.nextLine();

                        System.out.print("Enter Category: ");
                        String category = scn.nextLine();

                        System.out.print("Enter Total Copies: ");
                        int totalCopies = Integer.parseInt(scn.nextLine());

                        System.out.print("Enter Available Copies: ");
                        int availableCopies = Integer.parseInt(scn.nextLine());

                        Book book = new Book(bookId, title, author, category,
                                totalCopies, availableCopies);

                        if (bookService.addBook(book)) {
                            System.out.println("Book added successfully!");
                        } else {
                            System.out.println("Failed to add book.");
                        }
                        break;

                    // 2. VIEW ALL BOOKS
                    case 2:
                        ArrayList<Book> books = bookService.getAllBooks();

                        if (books.isEmpty()) {
                            System.out.println("No books found.");
                        } else {
                            for (Book b : books) {
                                System.out.println(
                                    "Book ID: " + b.getBookId()
                                    + " | Title: " + b.getTitle()
                                    + " | Author: " + b.getAuthor()
                                    + " | Category: " + b.getCategory()
                                    + " | Total Copies: " + b.getTotalCopies()
                                    + " | Available Copies: " + b.getAvailableCopies()
                                );
                            }
                        }
                        break;

                    // 3. SEARCH BOOK BY ID
                    case 3:
                        System.out.print("Enter Book ID: ");
                        int searchBookId = Integer.parseInt(scn.nextLine());

                        Book foundBook = bookService.getBookById(searchBookId);

                        if (foundBook != null) {
                            System.out.println("Book found!");
                            System.out.println("Title: " + foundBook.getTitle());
                            System.out.println("Author: " + foundBook.getAuthor());
                            System.out.println("Category: " + foundBook.getCategory());
                            System.out.println("Available Copies: " + foundBook.getAvailableCopies());
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    // 4. UPDATE BOOK
                    case 4:
                        System.out.print("Enter Book ID to update: ");
                        int updateBookId = Integer.parseInt(scn.nextLine());

                        Book existingBook = bookService.getBookById(updateBookId);

                        if (existingBook == null) {
                            System.out.println("Book not found.");
                            break;
                        }

                        System.out.print("Enter New Title: ");
                        String newTitle = scn.nextLine();

                        System.out.print("Enter New Author: ");
                        String newAuthor = scn.nextLine();

                        System.out.print("Enter New Category: ");
                        String newCategory = scn.nextLine();

                        System.out.print("Enter Total Copies: ");
                        int newTotalCopies = Integer.parseInt(scn.nextLine());

                        System.out.print("Enter Available Copies: ");
                        int newAvailableCopies = Integer.parseInt(scn.nextLine());

                        Book updatedBook = new Book(updateBookId, newTitle,
                                newAuthor, newCategory, newTotalCopies,
                                newAvailableCopies);

                        if (bookService.updateBook(updatedBook)) {
                            System.out.println("Book updated successfully!");
                        } else {
                            System.out.println("Book update failed.");
                        }
                        break;

                    // 5. DELETE BOOK
                    case 5:
                        System.out.print("Enter Book ID to delete: ");
                        int deleteBookId = Integer.parseInt(scn.nextLine());

                        if (bookService.deleteBook(deleteBookId)) {
                            System.out.println("Book deleted successfully!");
                        } else {
                            System.out.println("Book not found.");
                        }
                        break;

                    // 6. REGISTER MEMBER
                    case 6:
                        System.out.print("Enter Member ID: ");
                        int memberId = Integer.parseInt(scn.nextLine());

                        System.out.print("Enter Name: ");
                        String name = scn.nextLine();

                        System.out.print("Enter Email: ");
                        String email = scn.nextLine();

                        System.out.print("Enter Phone Number: ");
                        String phoneNumber = scn.nextLine();

                        Member member = new Member(memberId, name, email, phoneNumber);

                        if (memberService.addMember(member)) {
                            System.out.println("Member registered successfully!");
                        } else {
                            System.out.println("Member registration failed.");
                        }
                        break;

                    // 7. VIEW ALL MEMBERS
                    case 7:
                        ArrayList<Member> members = memberService.getAllMembers();

                        if (members.isEmpty()) {
                            System.out.println("No members found.");
                        } else {
                            for (Member m : members) {
                                System.out.println(
                                    "Member ID: " + m.getMemberId()
                                    + " | Name: " + m.getName()
                                    + " | Email: " + m.getEmail()
                                    + " | Phone: " + m.getPhoneNumber()
                                );
                            }
                        }
                        break;

                    // 8. SEARCH MEMBER BY ID
                    case 8:
                        System.out.print("Enter Member ID: ");
                        int searchMemberId = Integer.parseInt(scn.nextLine());

                        Member foundMember = memberService.getMemberById(searchMemberId);

                        if (foundMember != null) {
                            System.out.println("Member found!");
                            System.out.println("Name: " + foundMember.getName());
                            System.out.println("Email: " + foundMember.getEmail());
                            System.out.println("Phone: " + foundMember.getPhoneNumber());
                        } else {
                            System.out.println("Member not found.");
                        }
                        break;

                    // 9. UPDATE MEMBER
                    case 9:
                        System.out.print("Enter Member ID to update: ");
                        int updateMemberId = Integer.parseInt(scn.nextLine());

                        Member existingMember = memberService.getMemberById(updateMemberId);

                        if (existingMember == null) {
                            System.out.println("Member not found.");
                            break;
                        }

                        System.out.print("Enter New Name: ");
                        String newName = scn.nextLine();

                        System.out.print("Enter New Email: ");
                        String newEmail = scn.nextLine();

                        System.out.print("Enter New Phone Number: ");
                        String newPhone = scn.nextLine();

                        Member updatedMember = new Member(updateMemberId,
                                newName, newEmail, newPhone);

                        if (memberService.updateMember(updatedMember)) {
                            System.out.println("Member updated successfully!");
                        } else {
                            System.out.println("Member update failed.");
                        }
                        break;

                    // 10. DELETE MEMBER
                    case 10:
                        System.out.print("Enter Member ID to delete: ");
                        int deleteMemberId = Integer.parseInt(scn.nextLine());

                        if (memberService.deleteMember(deleteMemberId)) {
                            System.out.println("Member deleted successfully!");
                        } else {
                            System.out.println("Member not found.");
                        }
                        break;

                    // 11. ISSUE BOOK
                    case 11:
                        System.out.print("Enter Record ID: ");
                        int recordId = Integer.parseInt(scn.nextLine());

                        System.out.print("Enter Book ID: ");
                        int issueBookId = Integer.parseInt(scn.nextLine());

                        System.out.print("Enter Member ID: ");
                        int issueMemberId = Integer.parseInt(scn.nextLine());

                        System.out.print("Enter Due Date (yyyy-MM-dd): ");
                        LocalDate dueDate = LocalDate.parse(scn.nextLine());

                        BorrowRecord record = new BorrowRecord(
                                recordId,
                                issueBookId,
                                issueMemberId,
                                LocalDate.now(),
                                dueDate,
                                null,
                                "ISSUED"
                        );

                        if (borrowRecordService.issueBook(record)) {
                            System.out.println("Book issued successfully!");
                        } else {
                            System.out.println("Book unavailable or does not exist.");
                        }
                        break;

                    // 12. RETURN BOOK
                    case 12:
                        System.out.print("Enter Record ID: ");
                        int returnRecordId = Integer.parseInt(scn.nextLine());

                        if (borrowRecordService.returnBook(returnRecordId)) {
                            System.out.println("Book returned successfully!");
                        } else {
                            System.out.println("Invalid record or book already returned.");
                        }
                        break;

                    // 13. VIEW BORROWING HISTORY
                    case 13:
                        System.out.print("Enter Member ID: ");
                        int historyMemberId = Integer.parseInt(scn.nextLine());

                        ArrayList<BorrowRecord> history =
                                borrowRecordService.getBorrowedHistory(historyMemberId);

                        if (history.isEmpty()) {
                            System.out.println("No borrowing history found.");
                        } else {
                            for (BorrowRecord r : history) {
                                System.out.println(
                                    "Record ID: " + r.getRecordId()
                                    + " | Book ID: " + r.getBookId()
                                    + " | Member ID: " + r.getMemberId()
                                    + " | Issue Date: " + r.getIssueDate()
                                    + " | Due Date: " + r.getDueDate()
                                    + " | Return Date: " + r.getReturnDate()
                                    + " | Status: " + r.getStatus()
                                );
                            }
                        }
                        break;

                    // 14. EXIT
                    case 14:
                        running = false;
                        System.out.println("Thank you for using BookNest!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }

            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");

            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use yyyy-MM-dd format.");
            }
        }

        scn.close();
    }
}
