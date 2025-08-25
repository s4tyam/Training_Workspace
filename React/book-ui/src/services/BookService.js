import axios from "axios";

const BOOK_URI = "http://localhost:8384/library/book";

const getAllbooks = () => {
    return axios.get(BOOK_URI + "/getallbooks");
};

const addBook = (book) => {
    return axios.post(BOOK_URI + "/addbook", book);
};

const deleteBook = (id) => {
    return axios.delete(BOOK_URI + `/deletebook/${id}`);
};

const updateBook = (book) => {
    return axios.put(BOOK_URI + "/updatebook", book);
};

const getBookById = (id) => {
    return axios.get(BOOK_URI + `/getbookbyid/${id}`);
};

const Login_URI = "http://localhost:8384/library/login";

const validateUser = (user) => {
    return axios.post(Login_URI + "/validateUser", user)
} 

export { getAllbooks, addBook, deleteBook, updateBook, getBookById, validateUser};
