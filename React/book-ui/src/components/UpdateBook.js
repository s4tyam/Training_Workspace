import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getBookById, updateBook } from '../services/BookService';
import toast from 'react-hot-toast';

const UpdateBook = () => {
    const { id } = useParams();
    const navigate = useNavigate();

    const [book, setBook] = useState({
        bookId: '', 
        title: '',
        author: '',
        price: ''
    });

    const fetchBook = async () => {
        try {
            const bookId = parseInt(id, 10);
            const response = await getBookById(bookId);
            const fetchedBook = response.data;

            setBook({
                bookId: fetchedBook.bookId,
                title: fetchedBook.title,
                author: fetchedBook.author,
                price: fetchedBook.price
            });
            // console.log(fetchedBook);
        } catch (error) {
            console.error('Error fetching book:', error);
            toast.error('Failed to load book details');
        }
    };

    useEffect(() => {
        fetchBook();
    }, [id]);

    const handleChange = (e) => {
        setBook({
            ...book,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit =  (e) => {
        e.preventDefault();
        try {
             updateBook(book); 
            toast.success('Book updated successfully');
            navigate('/getallbooks'); 
        } catch (error) {
            console.error('Update failed:', error);
            toast.error('Failed to update book');
        }
    };

    return (
        <div className="container">
            <h2>Update Book</h2>
            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Book Id</label>
                    <input
                        type="text"
                        name="bookId"
                        value={book.bookId}
                        onChange={handleChange}
                        className="form-control"
                        readOnly
                    />
                </div>

                <div className="form-group">
                    <label>Title</label>
                    <input
                        type="text"
                        name="title"
                        value={book.title}
                        onChange={handleChange}
                        className="form-control"
                        required
                    />
                </div>

                <div className="form-group">
                    <label>Author</label>
                    <input
                        type="text"
                        name="author"
                        value={book.author}
                        onChange={handleChange}
                        className="form-control"
                        required
                    />
                </div>

                <div className="form-group">
                    <label>Price</label>
                    <input
                        type="number"
                        name="price"
                        value={book.price}
                        onChange={handleChange}
                        className="form-control"
                        required
                    />
                </div>

                <button type="submit" className="btn btn-primary mt-3">
                    Update Book
                </button>
            </form>
        </div>
    );
};

export default UpdateBook;
