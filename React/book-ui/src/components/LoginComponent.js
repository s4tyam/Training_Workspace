import React, { useState } from 'react'
import { validateUser } from '../services/BookService';
import { useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';

const LoginComponent = () => {
    const [user, setUser] = useState({
        username: "",
        password: ""
    })

    const navigate = useNavigate();

    const handleChange = (e) => {
        setUser({
            ...user,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit =  async(e) => {
        e.preventDefault();
        try {
            const {data} = await validateUser(user);
            console.log(data);
            sessionStorage.setItem("role", data.role);
            sessionStorage.setItem("loginstatus", true);
            navigate('/getallbooks');
        } catch (error) {
            console.error('Update failed:', error);
            toast.error('username not exit.');
        }
    };

  return (
    <div className="container">
            <h2>Login</h2>
            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Username: </label>
                    <input
                        type="text"
                        name="username"
                        value={user.username}
                        onChange={handleChange}
                        className="form-control"
                        required
                    />
                </div>

                <div className="form-group">
                    <label>Password: </label>
                    <input
                        type="password"
                        name="password"
                        value={user.password}
                        onChange={handleChange}
                        className="form-control"
                        required
                    />
                </div>

                <button type="submit" className="btn btn-primary mt-3">
                    Login
                </button>
            </form>
        </div>
  )
}

export default LoginComponent