import { useEffect, useState } from "react";
import API from "../api/api";

function FlightsPage() {
    const [flights, setFlights] = useState([]);
    const [form, setForm] = useState({
        flightNo: "",
        airline: "",
        origin: "",
        destination: "",
        departureTime: "",
        arrivalTime: "",
        status: "SCHEDULED",
        gateNo: "",
    });

    const loadFlights = async () => {
        const res = await API.get("/flights");
        setFlights(res.data);
    };

    useEffect(() => {
        loadFlights();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            await API.post("/flights", form);
            alert("Flight added successfully");
            setForm({
                flightNo: "",
                airline: "",
                origin: "",
                destination: "",
                departureTime: "",
                arrivalTime: "",
                status: "SCHEDULED",
                gateNo: "",
            });
            loadFlights();
        } catch (error) {
            alert("Error adding flight");
        }
    };

    return (
        <div>
            <h1>Flight Tracking Service</h1>

            <form className="form" onSubmit={handleSubmit}>
                <input
                    placeholder="Flight No"
                    value={form.flightNo}
                    onChange={(e) => setForm({ ...form, flightNo: e.target.value })}
                />

                <input
                    placeholder="Airline"
                    value={form.airline}
                    onChange={(e) => setForm({ ...form, airline: e.target.value })}
                />

                <input
                    placeholder="Origin"
                    value={form.origin}
                    onChange={(e) => setForm({ ...form, origin: e.target.value })}
                />

                <input
                    placeholder="Destination"
                    value={form.destination}
                    onChange={(e) => setForm({ ...form, destination: e.target.value })}
                />

                <input
                    type="datetime-local"
                    value={form.departureTime}
                    onChange={(e) => setForm({ ...form, departureTime: e.target.value })}
                />

                <input
                    type="datetime-local"
                    value={form.arrivalTime}
                    onChange={(e) => setForm({ ...form, arrivalTime: e.target.value })}
                />

                <select
                    value={form.status}
                    onChange={(e) => setForm({ ...form, status: e.target.value })}
                >
                    <option>SCHEDULED</option>
                    <option>DELAYED</option>
                    <option>BOARDING</option>
                    <option>DEPARTED</option>
                    <option>ARRIVED</option>
                    <option>CANCELLED</option>
                </select>

                <input
                    placeholder="Gate No"
                    value={form.gateNo}
                    onChange={(e) => setForm({ ...form, gateNo: e.target.value })}
                />

                <button type="submit">Add Flight</button>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Flight No</th>
                    <th>Airline</th>
                    <th>Route</th>
                    <th>Status</th>
                    <th>Gate</th>
                </tr>
                </thead>

                <tbody>
                {flights.map((f) => (
                    <tr key={f.id}>
                        <td>{f.id}</td>
                        <td>{f.flightNo}</td>
                        <td>{f.airline}</td>
                        <td>{f.origin} → {f.destination}</td>
                        <td>{f.status}</td>
                        <td>{f.gateNo}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

export default FlightsPage;