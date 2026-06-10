import { useEffect, useState } from "react";
import API from "../api/api";

function LostItemsPage() {
    const [items, setItems] = useState([]);
    const [keyword, setKeyword] = useState("");

    const [form, setForm] = useState({
        itemName: "",
        description: "",
        foundLocation: "",
        ownerName: "",
        ownerPhone: "",
        status: "FOUND",
    });

    const loadItems = async () => {
        const res = await API.get("/lost-items");
        setItems(res.data);
    };

    useEffect(() => {
        loadItems();
    }, []);

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            await API.post("/lost-items", form);
            alert("Lost item added successfully");

            setForm({
                itemName: "",
                description: "",
                foundLocation: "",
                ownerName: "",
                ownerPhone: "",
                status: "FOUND",
            });

            loadItems();
        } catch (error) {
            alert("Error adding item");
        }
    };

    const searchItems = async () => {
        if (!keyword.trim()) {
            loadItems();
            return;
        }

        const res = await API.get(`/lost-items/search?keyword=${keyword}`);
        setItems(res.data);
    };

    const markClaimed = async (id) => {
        await API.put(`/lost-items/${id}/claim`);
        alert("Item marked as claimed");
        loadItems();
    };

    return (
        <div>
            <h1>Lost Item Finding Service</h1>

            <div className="search-box">
                <input
                    placeholder="Search by item name or location"
                    value={keyword}
                    onChange={(e) => setKeyword(e.target.value)}
                />
                <button onClick={searchItems}>Search</button>
            </div>

            <form className="form" onSubmit={handleSubmit}>
                <input
                    placeholder="Item Name"
                    value={form.itemName}
                    onChange={(e) => setForm({ ...form, itemName: e.target.value })}
                />

                <input
                    placeholder="Description"
                    value={form.description}
                    onChange={(e) => setForm({ ...form, description: e.target.value })}
                />

                <input
                    placeholder="Found Location"
                    value={form.foundLocation}
                    onChange={(e) => setForm({ ...form, foundLocation: e.target.value })}
                />

                <input
                    placeholder="Owner Name"
                    value={form.ownerName}
                    onChange={(e) => setForm({ ...form, ownerName: e.target.value })}
                />

                <input
                    placeholder="Owner Phone"
                    value={form.ownerPhone}
                    onChange={(e) => setForm({ ...form, ownerPhone: e.target.value })}
                />

                <select
                    value={form.status}
                    onChange={(e) => setForm({ ...form, status: e.target.value })}
                >
                    <option>FOUND</option>
                    <option>LOST_REPORTED</option>
                    <option>CLAIMED</option>
                </select>

                <button type="submit">Add Item</button>
            </form>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Item</th>
                    <th>Location</th>
                    <th>Owner</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
                </thead>

                <tbody>
                {items.map((item) => (
                    <tr key={item.id}>
                        <td>{item.id}</td>
                        <td>{item.itemName}</td>
                        <td>{item.foundLocation}</td>
                        <td>{item.ownerName}</td>
                        <td>{item.status}</td>
                        <td>
                            {item.status !== "CLAIMED" && (
                                <button onClick={() => markClaimed(item.id)}>
                                    Mark Claimed
                                </button>
                            )}
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

export default LostItemsPage;