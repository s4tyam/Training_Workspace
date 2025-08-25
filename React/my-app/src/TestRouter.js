import React from 'react'
import {Link, Route, BrowserRouter as Router, Routes} from "react-router-dom" 

const TestRouter = () => {
  return (
    <Router>
        
            <Link to={"/home"}>Home</Link>
            <Link to={"/contact"}>contact</Link>
            <Link to={"/about"}>About</Link>
        <Routes>
            <Route path='/home' element = {<div>We are in the home Component</div>}/>;
            <Route path='/contact' element = {<div>We are in the contact Component</div>} />
            <Route path='/about' element = {<h1>About Component</h1>}/>
        </Routes>
    </Router>
  )
}

export default TestRouter