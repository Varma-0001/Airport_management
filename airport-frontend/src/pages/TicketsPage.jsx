import { useEffect, useState } from "react";
import API from "../api/api";

function TicketsPage() {
    const [tickets, setTickets] = useState([]);
    const [form, setForm] = useState({
        customerId: "",
        flightId: "",
        seatNo: "",
        ticketClass: "ECONOMY",
        price: "",
    });

    const loadTickets = async () => {
        const res = await API.get("/tickets");
        setTickets(res.data);
    };

    useEffect(() => {
        loadTickets();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            await API.post("/tickets", {
                ...form,
                customerId: Number(form.customerId),
                flightId: Number(form.flightId),
                price: Number(form.price),
            });

            alert("Ticket booked successfully");

            setForm({
                customerId: "",
                flightId: "",
                seatNo: "",
                ticketClass: "ECONOMY",
                price: "",
            });

            loadTickets();
        } catch (error) {
            alert("Error booking ticket. Check customer ID and flight ID.");
        }
    };

    return (
        <div>
            <h1>Ticket Booking</h1>

            <form className="form" onSubmit={handleSubmit}>
                <input
                    placeholder="Customer ID"
                    value={form.customerId}
                    onChange={(e) => setForm({ ...form, customerId: e.target.value })}
                />

                <input
                    placeholder="Flight ID"
                    value={form.flightId}
                    onChange={(e) => setForm({ ...form, flightId: e.target.value })}
                />

                <input
                    placeholder="Seat No"
                    value={form.seatNo}
                    onChange={(e) => setForm({ ...form, seatNo: e.target.value })}
                />

                <select
                    value={form.ticketClass}
                    onChange={(e) => setForm({ ...form, ticketClass: e.target.value })}
                >
                    <option>ECONOMY</option>
                    <option>BUSINESS</option>
                    <option>FIRST</option>
                </select>

                <input
                    placeholder="Price"
                    value={form.price}
                    onChange={(e) => setForm({ ...form, price: e.target.value })}
                />

                <button type="submit">Book Ticket</button>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Customer</th>
                    <th>Flight</th>
                    <th>Seat</th>
                    <th>Class</th>
                    <th>Price</th>
                    <th>Status</th>
                </tr>
                </thead>

                <tbody>
                {tickets.map((t) => (
                    <tr key={t.id}>
                        <td>{t.id}</td>
                        <td>{t.customerName}</td>
                        <td>{t.flightNo}</td>
                        <td>{t.seatNo}</td>
                        <td>{t.ticketClass}</td>
                        <td>{t.price}</td>
                        <td>{t.bookingStatus}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

export default TicketsPage;