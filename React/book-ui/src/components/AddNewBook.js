import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom';
import { addBook } from '../services/BookService';
import toast from "react-hot-toast"

const AddNewBook = () => {
    const [book, setBook] = useState({
        bookId: '',

    });
    const navigate = useNavigate();

    const handleChange = (event) => {
        const {name, value} = event.target;
        setBook({
            ...book,
            [name]: value
        })
    }

    const handleCancel = (event) => {
        event.preventDefault();
        navigate("/getallbooks")
    }

    const handleSubmit = async(event) => {
        event.preventDefault();
        try {
            if(book.bookId === '' || book.bookId.length === 0 || parseInt(book.bookId) === 0){
                toast.error("Book Id not be Zero")
                return;
            }
            await addBook(book);
            toast.success("Book Added Successfully.")
            navigate("/getallbooks", {state: {bookAdded: true}});
        } catch (error) {
            toast.error('Failed to add book');
        }
    }

  return (
    <div className='container'>
        <h1>New Registration of Book.</h1>
        <form>
            <label>Enter Book ID: </label>
            <input type='text' name='bookId' value={book.bookId} placeholder='Enter book Id' required onChange={handleChange} className='form-control'/>

            <label>Enter Book Title: </label>
            <input type='text' name='title' value={book.title} placeholder='Enter book Title' required onChange={handleChange} className='form-control'/>

            <label>Enter Book Author: </label>
            <input type='text' name='author' value={book.author} placeholder='Enter book Author' required onChange={handleChange} className='form-control'/>

            <label>Enter Book Price: </label>
            <input type='text' name='price' value={book.price} placeholder='Enter book Price' required onChange={handleChange} className='form-control'/>

            <button type='submit' className='ui button medium green' onClick={handleSubmit}> Add Book </button>
            <button type='submit' className="btn btn-warning" onClick={handleCancel}> Cancel </button>
        </form>

    </div>
  )
}

export default AddNewBook