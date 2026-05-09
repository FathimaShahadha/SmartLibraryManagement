/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package smartlibrarymanagementsystem;

/**
 *
 * @author DELL
 */
public abstract class K2557703_BookState {
     // Called when a user borrows the book
    public abstract void borrow(K2557703_Book book);

    // Called when a book is returned
    public abstract void returnBook(K2557703_Book book);

    // Called when a user reserves the book
    public abstract void reserve(K2557703_Book book);

    // simple name for debugging
    public abstract String getStateName();
}
