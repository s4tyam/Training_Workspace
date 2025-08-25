// import './App.css';
import GetAllBooks from './components/GetAllBooks';
import {BrowserRouter as Router, Routes, Route} from "react-router-dom"
import {Toaster} from "react-hot-toast"
import AddNewBook from './components/AddNewBook';
import UpdateBook from './components/UpdateBook';
import LoginComponent from './components/LoginComponent';
import Header from './components/Headers';

function App() {
  return (
    <Router>
      <Toaster position='top-right'/>
      <Header />
      <Routes>
        <Route path='/' element = {<LoginComponent />} />
        <Route path='/getallbooks' element = {<GetAllBooks />}/>
        <Route path='/addnewbook' element = {<AddNewBook />} />
        <Route path='/updatebook/:id' element = {<UpdateBook />} />
      </Routes>
    </Router>
    
  );
}

export default App;
