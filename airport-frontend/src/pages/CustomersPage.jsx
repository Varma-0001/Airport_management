import { useEffect, useState } from "react";
import API from "../api/api";

function CustomersPage() {
    const [customers, setCustomers] = useState([]);
    const [form, setForm] = useState({
        fullName: "",
        email: "",
        phone: "",
        passportNo: "",
    });

    const loadCustomers = async () => {
        const res = await API.get("/customers");
        setCustomers(res.data);
    };

    useEffect(() => {
        loadCustomers();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            await API.post("/customers", form);
            alert("Customer added successfully");
            setForm({ fullName: "", email: "", phone: "", passportNo: "" });
            loadCustomers();
        } catch (error) {
            alert("Error adding customer");
        }
    };

    return (
        <div>
            <h1>Customer Management</h1>

            <form className="form" onSubmit={handleSubmit}>
                <input
                    placeholder="Full Name"
                    value={form.fullName}
                    onChange={(e) => setForm({ ...form, fullName: e.target.value })}
                />

                <input
                    placeholder="Email"
                    value={form.email}
                    onChange={(e) => setForm({ ...form, email: e.target.value })}
                />

                <input
                    placeholder="Phone"
                    value={form.phone}
                    onChange={(e) => setForm({ ...form, phone: e.target.value })}
                />

                <input
                    placeholder="Passport Number"
                    value={form.passportNo}
                    onChange={(e) => setForm({ ...form, passportNo: e.target.value })}
                />

                <button type="submit">Add Customer</button>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Full Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Passport</th>
                </tr>
                </thead>

                <tbody>
                {customers.map((c) => (
                    <tr key={c.id}>
                        <td>{c.id}</td>
                        <td>{c.fullName}</td>
                        <td>{c.email}</td>
                        <td>{c.phone}</td>
                        <td>{c.passportNo}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

export default CustomersPage;