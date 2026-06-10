import { useEffect, useState } from "react";
import API from "../api/api";

function LuggagePage() {
    const [luggageList, setLuggageList] = useState([]);
    const [searchTag, setSearchTag] = useState("");
    const [tracked, setTracked] = useState(null);

    const [form, setForm] = useState({
        tagNo: "",
        ticketId: "",
        currentLocation: "",
        status: "CHECKED_IN",
    });

    const loadLuggage = async () => {
        const res = await API.get("/luggage");
        setLuggageList(res.data);
    };

    useEffect(() => {
        loadLuggage();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            await API.post("/luggage", {
                ...form,
                ticketId: Number(form.ticketId),
            });

            alert("Luggage added successfully");

            setForm({
                tagNo: "",
                ticketId: "",
                currentLocation: "",
                status: "CHECKED_IN",
            });

            loadLuggage();
        } catch (error) {
            alert("Error adding luggage. Check ticket ID.");
        }
    };

    const trackLuggage = async () => {
        try {
            const res = await API.get(`/luggage/track/${searchTag}`);
            setTracked(res.data);
        } catch (error) {
            alert("Luggage not found");
            setTracked(null);
        }
    };

    return (
        <div>
            <h1>Luggage Tracking</h1>

            <div className="search-box">
                <input
                    placeholder="Enter luggage tag number"
                    value={searchTag}
                    onChange={(e) => setSearchTag(e.target.value)}
                />
                <button onClick={trackLuggage}>Track</button>
            </div>

            {tracked && (
                <div className="card">
                    <h3>Tracking Result</h3>
                    <p><b>Tag:</b> {tracked.tagNo}</p>
                    <p><b>Customer:</b> {tracked.customerName}</p>
                    <p><b>Flight:</b> {tracked.flightNo}</p>
                    <p><b>Location:</b> {tracked.currentLocation}</p>
                    <p><b>Status:</b> {tracked.status}</p>
                </div>
            )}

            <form className="form" onSubmit={handleSubmit}>
                <input
                    placeholder="Tag No"
                    value={form.tagNo}
                    onChange={(e) => setForm({ ...form, tagNo: e.target.value })}
                />

                <input
                    placeholder="Ticket ID"
                    value={form.ticketId}
                    onChange={(e) => setForm({ ...form, ticketId: e.target.value })}
                />

                <input
                    placeholder="Current Location"
                    value={form.currentLocation}
                    onChange={(e) => setForm({ ...form, currentLocation: e.target.value })}
                />

                <select
                    value={form.status}
                    onChange={(e) => setForm({ ...form, status: e.target.value })}
                >
                    <option>CHECKED_IN</option>
                    <option>LOADED</option>
                    <option>IN_TRANSIT</option>
                    <option>ARRIVED</option>
                    <option>MISSING</option>
                    <option>CLAIMED</option>
                </select>

                <button type="submit">Add Luggage</button>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Tag No</th>
                    <th>Customer</th>
                    <th>Flight</th>
                    <th>Location</th>
                    <th>Status</th>
                </tr>
                </thead>

                <tbody>
                {luggageList.map((l) => (
                    <tr key={l.id}>
                        <td>{l.id}</td>
                        <td>{l.tagNo}</td>
                        <td>{l.customerName}</td>
                        <td>{l.flightNo}</td>
                        <td>{l.currentLocation}</td>
                        <td>{l.status}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

export default LuggagePage;