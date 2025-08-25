import { useEffect, useState } from 'react';
import {deleteBook, getAllbooks} from "../services/BookService";
import { Link, useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';

const GetAllBooks = () => {
    const [books, setBooks] = useState([]);
    const navigate = useNavigate();
    const role = sessionStorage.getItem("role");

    const getAllBook = async () => {
        try {
            const response = await getAllbooks();
            setBooks(response.data);
        } catch (error) {
            console.error('Error fetching books:', error);
        }
    };

    useEffect(() => {
       getAllBook();
    }, []);

    const handleDelete = (bookId) => {
        try {
            deleteBook(bookId);
            toast.success("Book Deleted Successfully");
            getAllBook();
            navigate(0)
        } catch (error) {
            toast.error("Something goes wrong while deleting")
        }
    }

    return (
        <div className='container'>
            <h1>Book Information of Library</h1>
            <table className='table table-striped'>
                <thead>
                    <tr align="left">
                        <th>BOOK ID</th>
                        <th>TITLE</th>
                        <th>AUTHOR</th>
                        <th>PRICE</th>
                    </tr>
                </thead>
                <tbody>
                    {
                        books.map((b) => (
                            <tr key={b.bookId} align = "left">
                                <td>{b.bookId}</td>
                                <td>{b.title}</td>
                                <td>{b.author}</td>
                                <td>{b.price}</td>
                                {
                                    role === 'Admin' ? <>
                                    
                                <td>
                                    <Link to={`/updatebook/${b.bookId}`}>
                                        <button className='btn btn-warning'>Update</button>
                                    </Link>
                                </td>
                                <td><button className='btn btn-danger' onClick={() => handleDelete(b.bookId)}>Delete</button></td>
                                </> : <></>
                                }
                            </tr>
                        ))
                    }
                </tbody>
            </table>
            {
                role === 'Admin' ? <Link to={"/addnewbook"}><button className='btn btn-success'> Add new Book </button> </Link> : <></>
            }
            
        </div>
    );
};

export default GetAllBooks;
