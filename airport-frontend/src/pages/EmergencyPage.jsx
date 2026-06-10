import { useEffect, useState } from "react";
import API from "../api/api";

function EmergencyPage() {
    const [requests, setRequests] = useState([]);

    const [form, setForm] = useState({
        requesterName: "",
        phone: "",
        location: "",
        message: "",
    });

    const loadRequests = async () => {
        const res = await API.get("/emergencies");
        setRequests(res.data);
    };

    useEffect(() => {
        loadRequests();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            await API.post("/emergencies", form);
            alert("Emergency request submitted");

            setForm({
                requesterName: "",
                phone: "",
                location: "",
                message: "",
            });

            loadRequests();
        } catch (error) {
            alert("Error submitting emergency request");
        }
    };

    const updateStatus = async (id, status) => {
        await API.put(`/emergencies/${id}/status?status=${status}`);
        loadRequests();
    };

    return (
        <div>
            <h1>Emergency Help Contact</h1>

            <form className="form" onSubmit={handleSubmit}>
                <input
                    placeholder="Requester Name"
                    value={form.requesterName}
                    onChange={(e) => setForm({ ...form, requesterName: e.target.value })}
                />

                <input
                    placeholder="Phone"
                    value={form.phone}
                    onChange={(e) => setForm({ ...form, phone: e.target.value })}
                />

                <input
                    placeholder="Location"
                    value={form.location}
                    onChange={(e) => setForm({ ...form, location: e.target.value })}
                />

                <input
                    placeholder="Message"
                    value={form.message}
                    onChange={(e) => setForm({ ...form, message: e.target.value })}
                />

                <button type="submit">Submit Emergency</button>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Requester</th>
                    <th>Phone</th>
                    <th>Location</th>
                    <th>Message</th>
                    <th>Status</th>
                    <th>Update</th>
                </tr>
                </thead>

                <tbody>
                {requests.map((r) => (
                    <tr key={r.id}>
                        <td>{r.id}</td>
                        <td>{r.requesterName}</td>
                        <td>{r.phone}</td>
                        <td>{r.location}</td>
                        <td>{r.message}</td>
                        <td>{r.status}</td>
                        <td>
                            <button onClick={() => updateStatus(r.id, "IN_PROGRESS")}>
                                In Progress
                            </button>
                            <button onClick={() => updateStatus(r.id, "RESOLVED")}>
                                Resolved
                            </button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

export default EmergencyPage;