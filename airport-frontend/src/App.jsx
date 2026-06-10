import { useEffect, useState } from "react";
import API from "./api/api";
import "./App.css";

function PasswordInput({ value, onChange, placeholder }) {
    const [show, setShow] = useState(false);

    return (
        <div className="password-box">
            <input
                type={show ? "text" : "password"}
                placeholder={placeholder}
                value={value}
                onChange={onChange}
            />
            <button type="button" onClick={() => setShow(!show)}>
                {show ? "Hide" : "Show"}
            </button>
        </div>
    );
}

function App() {
    const [page, setPage] = useState("home");
    const [authMode, setAuthMode] = useState("login");
    const [auth, setAuth] = useState(() => {
        const saved = localStorage.getItem("airportAuth");
        return saved ? JSON.parse(saved) : null;
    });

    const logout = () => {
        localStorage.removeItem("airportAuth");
        setAuth(null);
        setPage("home");
    };

    if (auth?.role === "USER") {
        return <UserPortal auth={auth} logout={logout} />;
    }

    if (auth?.role === "ADMIN") {
        return <AdminPortal auth={auth} logout={logout} />;
    }

    return (
        <div>
            <Navbar setPage={setPage} setAuthMode={setAuthMode} />

            {page === "home" && <HomePage setPage={setPage} setAuthMode={setAuthMode} />}
            {page === "flights" && <PublicFlightSearch />}
            {page === "auth" && (
                <AuthPage
                    activeTab={authMode}
                    setActiveTab={setAuthMode}
                    setAuth={setAuth}
                    setPage={setPage}
                />
            )}
        </div>
    );
}

function Navbar({ setPage, setAuthMode }) {
    const openAuth = (mode) => {
        setAuthMode(mode);
        setPage("auth");
    };

    return (
        <nav className="navbar">
            <button className="brand-button" onClick={() => setPage("home")}>
                <span>SkyPort</span>
                <small>Airport Operations</small>
            </button>
            <div>
                <button onClick={() => setPage("home")}>Home</button>
                <button onClick={() => setPage("flights")}>Search Flights</button>
                <button onClick={() => openAuth("login")}>Account</button>
            </div>
        </nav>
    );
}

function HomePage({ setPage, setAuthMode }) {
    const openRegister = () => {
        setAuthMode("register");
        setPage("auth");
    };

    return (
        <div className="hero">
            <section className="hero-card">
                <div className="hero-copy">
                    <p className="eyebrow">Airport passenger portal</p>
                    <h1>SkyPort Airport Management System</h1>
                    <p>
                        Search flights, book tickets, track luggage, report lost items,
                        and contact emergency support from one focused airport workspace.
                    </p>

                    <div className="hero-actions">
                        <button onClick={() => setPage("flights")}>Search Flights</button>
                        <button className="secondary-button" onClick={openRegister}>
                            Create Account
                        </button>
                    </div>
                </div>

                <div className="flight-board">
                    <div>
                        <span>Gate</span>
                        <strong>A12</strong>
                    </div>
                    <div>
                        <span>Status</span>
                        <strong>BOARDING</strong>
                    </div>
                    <div>
                        <span>Route</span>
                        <strong>CMB to DXB</strong>
                    </div>
                </div>
            </section>

            <section className="quick-stats">
                <div>
                    <strong>24/7</strong>
                    <span>Emergency desk</span>
                </div>
                <div>
                    <strong>Live</strong>
                    <span>Luggage updates</span>
                </div>
                <div>
                    <strong>Email</strong>
                    <span>Lost item replies</span>
                </div>
            </section>

            <section className="features">
                <div>
                    <span className="feature-icon">FL</span>
                    <h3>Flight Tracking</h3>
                    <p>Search through and transit flights by country.</p>
                </div>
                <div>
                    <span className="feature-icon">TK</span>
                    <h3>Online Ticket Booking</h3>
                    <p>Book your flight and complete a demo card payment.</p>
                </div>
                <div>
                    <span className="feature-icon">BG</span>
                    <h3>Luggage Tracking</h3>
                    <p>Track baggage using flight ID and departure date.</p>
                </div>
                <div>
                    <span className="feature-icon">HP</span>
                    <h3>Passenger Help</h3>
                    <p>Report lost items and receive admin replies by email.</p>
                </div>
            </section>
        </div>
    );
}

function AuthPage({ activeTab, setActiveTab, setAuth, setPage }) {
    return (
        <div className="auth-page">
            <section className="auth-shell">
                <div className="auth-info">
                    <p className="eyebrow">Secure access</p>
                    <h1>Manage every airport journey from one account.</h1>
                    <p>
                        Use the same access center for passenger registration, passenger
                        login, email verification, and admin control.
                    </p>
                    <div className="auth-highlights">
                        <span>6 digit email verification</span>
                        <span>Passenger booking workspace</span>
                        <span>Admin operations dashboard</span>
                    </div>
                </div>

                <div className="auth-panel">
                    <div className="auth-tabs">
                        <button
                            className={activeTab === "login" ? "active" : ""}
                            onClick={() => setActiveTab("login")}
                            type="button"
                        >
                            User Login
                        </button>
                        <button
                            className={activeTab === "register" ? "active" : ""}
                            onClick={() => setActiveTab("register")}
                            type="button"
                        >
                            Register
                        </button>
                        <button
                            className={activeTab === "admin" ? "active" : ""}
                            onClick={() => setActiveTab("admin")}
                            type="button"
                        >
                            Admin
                        </button>
                    </div>

                    {activeTab === "login" && <LoginPage setAuth={setAuth} />}
                    {activeTab === "register" && (
                        <RegisterPage setActiveTab={setActiveTab} />
                    )}
                    {activeTab === "verify" && (
                        <VerifyPage setActiveTab={setActiveTab} />
                    )}
                    {activeTab === "admin" && <AdminLoginPage setAuth={setAuth} />}
                </div>
            </section>
        </div>
    );
}

function RegisterPage({ setActiveTab }) {
    const [form, setForm] = useState({
        username: "",
        password: "",
        email: "",
    });

    const register = async (e) => {
        e.preventDefault();

        try {
            await API.post("/auth/register-request", form);
            alert("Verification code sent to your email");
            setActiveTab("verify");
        } catch (error) {
            alert(error.response?.data?.error || "Registration failed");
        }
    };

    return (
        <form className="auth-card" onSubmit={register}>
            <h1>Create Account</h1>
            <p>Enter your passenger details to receive a 6 digit email code.</p>

            <input
                placeholder="Username"
                value={form.username}
                onChange={(e) => setForm({ ...form, username: e.target.value })}
            />

            <PasswordInput
                placeholder="Password"
                value={form.password}
                onChange={(e) => setForm({ ...form, password: e.target.value })}
            />

            <input
                placeholder="Valid Email Address"
                value={form.email}
                onChange={(e) => setForm({ ...form, email: e.target.value })}
            />

            <button type="submit">Send Verification Code</button>
        </form>
    );
}

function VerifyPage({ setActiveTab }) {
    const [form, setForm] = useState({
        email: "",
        code: "",
    });

    const verify = async (e) => {
        e.preventDefault();

        try {
            await API.post("/auth/verify", form);
            alert("Account created successfully. Please login.");
            setActiveTab("login");
        } catch (error) {
            alert(error.response?.data?.error || "Verification failed");
        }
    };

    return (
        <form className="auth-card" onSubmit={verify}>
            <h1>Email Verification</h1>
            <p>Enter the email address and 6 digit code from your inbox.</p>

            <input
                placeholder="Email Address"
                value={form.email}
                onChange={(e) => setForm({ ...form, email: e.target.value })}
            />

            <input
                placeholder="6 Digit Verification Code"
                value={form.code}
                onChange={(e) => setForm({ ...form, code: e.target.value })}
            />

            <button type="submit">Verify Account</button>
            <button className="secondary-button" type="button" onClick={() => setActiveTab("register")}>
                Back to Register
            </button>
        </form>
    );
}

function LoginPage({ setAuth }) {
    const [form, setForm] = useState({
        username: "",
        password: "",
    });

    const login = async (e) => {
        e.preventDefault();

        try {
            const res = await API.post("/auth/login", form);
            localStorage.setItem("airportAuth", JSON.stringify(res.data));
            setAuth(res.data);
        } catch (error) {
            alert(error.response?.data?.error || "Login failed");
        }
    };

    return (
        <form className="auth-card" onSubmit={login}>
            <h1>User Login</h1>
            <p>Open your passenger dashboard, bookings, and luggage tracking.</p>

            <input
                placeholder="Username"
                value={form.username}
                onChange={(e) => setForm({ ...form, username: e.target.value })}
            />

            <PasswordInput
                placeholder="Password"
                value={form.password}
                onChange={(e) => setForm({ ...form, password: e.target.value })}
            />

            <button type="submit">Login</button>
        </form>
    );
}

function AdminLoginPage({ setAuth }) {
    const [form, setForm] = useState({
        username: "",
        password: "",
    });

    const login = async (e) => {
        e.preventDefault();

        try {
            const res = await API.post("/auth/admin-login", form);
            localStorage.setItem("airportAuth", JSON.stringify(res.data));
            setAuth(res.data);
        } catch (error) {
            alert(error.response?.data?.error || "Admin login failed");
        }
    };

    return (
        <form className="auth-card" onSubmit={login}>
            <h1>Admin Login</h1>
            <p>Admin credentials are hidden and must be entered manually.</p>

            <input
                placeholder="Admin Username"
                value={form.username}
                onChange={(e) => setForm({ ...form, username: e.target.value })}
            />

            <PasswordInput
                placeholder="Admin Password"
                value={form.password}
                onChange={(e) => setForm({ ...form, password: e.target.value })}
            />

            <button type="submit">Login as Admin</button>
        </form>
    );
}

function PublicFlightSearch() {
    const [country, setCountry] = useState("");
    const [flights, setFlights] = useState([]);

    const searchFlights = async () => {
        const res = await API.get(`/public/flights?country=${country}`);
        setFlights(res.data);
    };

    useEffect(() => {
        searchFlights();
    }, []);

    return (
        <div className="page">
            <div className="page-header">
                <p className="eyebrow">Flight finder</p>
                <h1>Search Flights</h1>
                <p>Filter available through and transit flights by country.</p>
            </div>

            <div className="search-box">
                <input
                    placeholder="Enter country, example: United Kingdom"
                    value={country}
                    onChange={(e) => setCountry(e.target.value)}
                />
                <button onClick={searchFlights}>Search</button>
            </div>

            <FlightTable flights={flights} />
        </div>
    );
}

function UserPortal({ auth, logout }) {
    const [tab, setTab] = useState("summary");
    const navItems = [
        ["summary", "Summary"],
        ["book", "Book Ticket"],
        ["luggage", "Luggage Tracking"],
        ["lost", "Lost Item Report"],
        ["emergency", "Emergency Help"],
    ];

    return (
        <div className="dashboard-layout">
            <aside className="sidebar">
                <div className="sidebar-profile">
                    <span>{auth.username?.slice(0, 2).toUpperCase()}</span>
                    <div>
                        <h2>User Portal</h2>
                        <p>{auth.username}</p>
                    </div>
                </div>

                {navItems.map(([key, label]) => (
                    <button
                        className={tab === key ? "active" : ""}
                        key={key}
                        onClick={() => setTab(key)}
                    >
                        {label}
                    </button>
                ))}
                <button className="logout" onClick={logout}>Logout</button>
            </aside>

            <main className="dashboard-content">
                <DashboardTopbar
                    title="Passenger Workspace"
                    subtitle="Book flights, track baggage, and contact airport support."
                    badge={auth.email}
                />
                {tab === "summary" && <UserSummary auth={auth} />}
                {tab === "book" && <BookTicket auth={auth} />}
                {tab === "luggage" && <LuggageTracking auth={auth} />}
                {tab === "lost" && <LostItemReport auth={auth} />}
                {tab === "emergency" && <EmergencyHelp auth={auth} />}
            </main>
        </div>
    );
}

function DashboardTopbar({ title, subtitle, badge }) {
    return (
        <header className="dashboard-topbar">
            <div>
                <p className="eyebrow">SkyPort control panel</p>
                <h1>{title}</h1>
                <p>{subtitle}</p>
            </div>
            <span>{badge}</span>
        </header>
    );
}

function UserSummary({ auth }) {
    const [tickets, setTickets] = useState([]);

    const loadTickets = async () => {
        const res = await API.get(`/user/tickets/${auth.userId}`);
        setTickets(res.data);
    };

    useEffect(() => {
        loadTickets();
    }, []);

    const printTicket = (ticket) => {
        const content = `
      <html>
        <head>
          <title>Flight Ticket</title>
          <style>
            body { font-family: Arial; padding: 30px; }
            .ticket { border: 2px solid #0f4c81; padding: 25px; border-radius: 12px; }
            h1 { color: #0f4c81; }
            p { font-size: 16px; }
          </style>
        </head>
        <body>
          <div class="ticket">
            <h1>SkyPort Flight Ticket</h1>
            <p><b>Ticket ID:</b> ${ticket.ticketId}</p>
            <p><b>Passenger:</b> ${ticket.passengerName}</p>
            <p><b>Email:</b> ${ticket.passengerEmail}</p>
            <p><b>Flight ID:</b> ${ticket.flightId}</p>
            <p><b>Flight No:</b> ${ticket.flightNo}</p>
            <p><b>Country:</b> ${ticket.country}</p>
            <p><b>Destination:</b> ${ticket.destination}</p>
            <p><b>Seat:</b> ${ticket.seatNo}</p>
            <p><b>Class:</b> ${ticket.ticketClass}</p>
            <p><b>Price:</b> LKR ${ticket.price}</p>
            <p><b>Payment:</b> ${ticket.paymentStatus}</p>
          </div>
          <script>window.print();</script>
        </body>
      </html>
    `;

        const win = window.open("", "_blank");
        win.document.write(content);
        win.document.close();
    };

    return (
        <div>
            <h1>Journey History</h1>

            <table>
                <thead>
                <tr>
                    <th>Ticket</th>
                    <th>Passenger</th>
                    <th>Flight</th>
                    <th>Country</th>
                    <th>Seat</th>
                    <th>Payment</th>
                    <th>Print</th>
                </tr>
                </thead>

                <tbody>
                {tickets.map((t) => (
                    <tr key={t.ticketId}>
                        <td>{t.ticketId}</td>
                        <td>{t.passengerName}</td>
                        <td>{t.flightId} - {t.flightNo}</td>
                        <td>{t.country}</td>
                        <td>{t.seatNo}</td>
                        <td>{t.paymentStatus}</td>
                        <td>
                            <button onClick={() => printTicket(t)}>Print PDF</button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

function BookTicket({ auth }) {
    const [country, setCountry] = useState("");
    const [flights, setFlights] = useState([]);

    const [form, setForm] = useState({
        flightId: "",
        passengerName: "",
        passengerEmail: auth.email,
        seatNo: "",
        ticketClass: "ECONOMY",
        price: 150000,
        cardHolder: "",
        cardNumber: "",
        expiryDate: "",
        cvv: "",
    });

    const searchFlights = async () => {
        const res = await API.get(`/public/flights?country=${country}`);
        setFlights(res.data);
    };

    const bookTicket = async (e) => {
        e.preventDefault();

        try {
            await API.post("/user/tickets", {
                ...form,
                userId: auth.userId,
                price: Number(form.price),
            });

            alert("Ticket booked and payment completed");
        } catch (error) {
            alert(error.response?.data?.error || "Ticket booking failed");
        }
    };

    return (
        <div>
            <h1>Book Flight Ticket</h1>

            <div className="search-box">
                <input
                    placeholder="Select country first, example: Japan"
                    value={country}
                    onChange={(e) => setCountry(e.target.value)}
                />
                <button onClick={searchFlights}>Find Flights</button>
            </div>

            <form className="form-grid" onSubmit={bookTicket}>
                <select
                    value={form.flightId}
                    onChange={(e) => setForm({ ...form, flightId: e.target.value })}
                >
                    <option value="">Select Flight</option>
                    {flights.map((f) => (
                        <option key={f.flightId} value={f.flightId}>
                            {f.flightId} - {f.flightNo} - {f.flightType}
                            {f.transitStop ? ` via ${f.transitStop}` : ""}
                        </option>
                    ))}
                </select>

                <input
                    placeholder="Passenger Name"
                    value={form.passengerName}
                    onChange={(e) => setForm({ ...form, passengerName: e.target.value })}
                />

                <input
                    placeholder="Passenger Email"
                    value={form.passengerEmail}
                    onChange={(e) => setForm({ ...form, passengerEmail: e.target.value })}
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
                    placeholder="Price LKR"
                    value={form.price}
                    onChange={(e) => setForm({ ...form, price: e.target.value })}
                />

                <input
                    placeholder="Card Holder Name"
                    value={form.cardHolder}
                    onChange={(e) => setForm({ ...form, cardHolder: e.target.value })}
                />

                <input
                    placeholder="Card Number"
                    value={form.cardNumber}
                    onChange={(e) => setForm({ ...form, cardNumber: e.target.value })}
                />

                <input
                    placeholder="Expiry Date MM/YY"
                    value={form.expiryDate}
                    onChange={(e) => setForm({ ...form, expiryDate: e.target.value })}
                />

                <PasswordInput
                    placeholder="CVV"
                    value={form.cvv}
                    onChange={(e) => setForm({ ...form, cvv: e.target.value })}
                />

                <button type="submit">Pay and Book Ticket</button>
            </form>
        </div>
    );
}

function LuggageTracking({ auth }) {
    const [form, setForm] = useState({
        flightId: "",
        departureDate: "",
    });

    const [results, setResults] = useState([]);

    const track = async () => {
        try {
            const res = await API.get(
                `/user/luggage/track?userId=${auth.userId}&flightId=${form.flightId}&departureDate=${form.departureDate}`
            );
            setResults(res.data);
        } catch {
            alert("No luggage tracking found");
        }
    };

    return (
        <div>
            <h1>Luggage Tracking</h1>

            <div className="search-box">
                <input
                    placeholder="Flight ID"
                    value={form.flightId}
                    onChange={(e) => setForm({ ...form, flightId: e.target.value })}
                />

                <input
                    type="date"
                    value={form.departureDate}
                    onChange={(e) => setForm({ ...form, departureDate: e.target.value })}
                />

                <button onClick={track}>Track Luggage</button>
            </div>

            <table>
                <thead>
                <tr>
                    <th>Tag</th>
                    <th>Flight</th>
                    <th>Date</th>
                    <th>Location</th>
                    <th>Status</th>
                </tr>
                </thead>

                <tbody>
                {results.map((r) => (
                    <tr key={r.id}>
                        <td>{r.tagNo}</td>
                        <td>{r.flightId} - {r.flightNo}</td>
                        <td>{r.departureDate}</td>
                        <td>{r.currentLocation}</td>
                        <td>{r.status}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

function LostItemReport({ auth }) {
    const [form, setForm] = useState({
        flightId: "",
        departureDate: "",
        fullName: "",
        email: auth.email,
        itemDescription: "",
    });

    const submit = async (e) => {
        e.preventDefault();

        try {
            await API.post("/user/lost-items", {
                ...form,
                userId: auth.userId,
            });

            alert("Lost item report submitted");
            setForm({
                flightId: "",
                departureDate: "",
                fullName: "",
                email: auth.email,
                itemDescription: "",
            });
        } catch (error) {
            alert(error.response?.data?.error || "Submission failed");
        }
    };

    return (
        <div>
            <h1>Lost Item Report</h1>

            <form className="form-grid" onSubmit={submit}>
                <input
                    placeholder="Flight ID"
                    value={form.flightId}
                    onChange={(e) => setForm({ ...form, flightId: e.target.value })}
                />

                <input
                    type="date"
                    value={form.departureDate}
                    onChange={(e) => setForm({ ...form, departureDate: e.target.value })}
                />

                <input
                    placeholder="Full Name"
                    value={form.fullName}
                    onChange={(e) => setForm({ ...form, fullName: e.target.value })}
                />

                <input
                    placeholder="Valid Email Address"
                    value={form.email}
                    onChange={(e) => setForm({ ...form, email: e.target.value })}
                />

                <textarea
                    placeholder="Describe the lost item"
                    value={form.itemDescription}
                    onChange={(e) => setForm({ ...form, itemDescription: e.target.value })}
                />

                <button type="submit">Submit Lost Item Report</button>
            </form>
        </div>
    );
}

function EmergencyHelp({ auth }) {
    const [form, setForm] = useState({
        fullName: "",
        email: auth.email,
        phone: "",
        location: "",
        message: "",
    });

    const submit = async (e) => {
        e.preventDefault();

        try {
            await API.post("/user/emergencies", {
                ...form,
                userId: auth.userId,
            });

            alert("Emergency message submitted");
        } catch (error) {
            alert(error.response?.data?.error || "Emergency submission failed");
        }
    };

    return (
        <div>
            <h1>Emergency Help</h1>

            <form className="form-grid" onSubmit={submit}>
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
                    placeholder="Current Airport Location"
                    value={form.location}
                    onChange={(e) => setForm({ ...form, location: e.target.value })}
                />

                <textarea
                    placeholder="Emergency message"
                    value={form.message}
                    onChange={(e) => setForm({ ...form, message: e.target.value })}
                />

                <button type="submit">Submit Emergency</button>
            </form>
        </div>
    );
}

function AdminPortal({ auth, logout }) {
    const [tab, setTab] = useState("summary");
    const navItems = [
        ["summary", "Summary"],
        ["flights", "Add Flights"],
        ["tickets", "Tickets"],
        ["inquiries", "Lost Item Inquiries"],
        ["emergencies", "Emergencies"],
    ];

    return (
        <div className="dashboard-layout">
            <aside className="sidebar admin-sidebar">
                <div className="sidebar-profile">
                    <span>AD</span>
                    <div>
                        <h2>Admin Portal</h2>
                        <p>{auth.username}</p>
                    </div>
                </div>

                {navItems.map(([key, label]) => (
                    <button
                        className={tab === key ? "active" : ""}
                        key={key}
                        onClick={() => setTab(key)}
                    >
                        {label}
                    </button>
                ))}
                <button className="logout" onClick={logout}>Logout</button>
            </aside>

            <main className="dashboard-content">
                <DashboardTopbar
                    title="Admin Operations"
                    subtitle="Monitor bookings, flights, lost item replies, and urgent messages."
                    badge="Admin mode"
                />
                {tab === "summary" && <AdminSummary />}
                {tab === "flights" && <AdminFlights />}
                {tab === "tickets" && <AdminTickets />}
                {tab === "inquiries" && <AdminInquiries />}
                {tab === "emergencies" && <AdminEmergencies />}
            </main>
        </div>
    );
}

function AdminSummary() {
    const [summary, setSummary] = useState(null);

    useEffect(() => {
        API.get("/admin/summary").then((res) => setSummary(res.data));
    }, []);

    if (!summary) return <p>Loading summary...</p>;

    return (
        <div>
            <h1>Admin Summary</h1>

            <div className="summary-grid">
                <div><h2>{summary.totalUsers}</h2><p>Users</p></div>
                <div><h2>{summary.totalFlights}</h2><p>Flights</p></div>
                <div><h2>{summary.totalTickets}</h2><p>Tickets</p></div>
                <div><h2>{summary.totalLostItemReports}</h2><p>Lost Item Reports</p></div>
                <div><h2>{summary.totalEmergencyMessages}</h2><p>Emergencies</p></div>
            </div>
        </div>
    );
}

function AdminFlights() {
    const [flights, setFlights] = useState([]);

    const [form, setForm] = useState({
        flightNo: "",
        country: "",
        airline: "",
        origin: "",
        destination: "",
        departureTime: "",
        arrivalTime: "",
        status: "SCHEDULED",
        gateNo: "",
        flightType: "THROUGH",
        transitStop: "",
    });

    const loadFlights = async () => {
        const res = await API.get("/admin/flights");
        setFlights(res.data);
    };

    useEffect(() => {
        loadFlights();
    }, []);

    const addFlight = async (e) => {
        e.preventDefault();

        try {
            await API.post("/admin/flights", form);
            alert("Flight added successfully");
            loadFlights();
        } catch (error) {
            alert(error.response?.data?.error || "Adding flight failed");
        }
    };

    return (
        <div>
            <h1>Add Flight Details</h1>

            <form className="form-grid" onSubmit={addFlight}>
                <input
                    placeholder="Flight No"
                    value={form.flightNo}
                    onChange={(e) => setForm({ ...form, flightNo: e.target.value })}
                />

                <input
                    placeholder="Country"
                    value={form.country}
                    onChange={(e) => setForm({ ...form, country: e.target.value })}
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

                <select
                    value={form.flightType}
                    onChange={(e) => setForm({ ...form, flightType: e.target.value })}
                >
                    <option>THROUGH</option>
                    <option>TRANSIT</option>
                </select>

                <input
                    placeholder="Transit Stop, example: Dubai"
                    value={form.transitStop}
                    onChange={(e) => setForm({ ...form, transitStop: e.target.value })}
                />

                <button type="submit">Add Flight</button>
            </form>

            <FlightTable flights={flights} />
        </div>
    );
}

function AdminTickets() {
    const [tickets, setTickets] = useState([]);

    useEffect(() => {
        API.get("/admin/tickets").then((res) => setTickets(res.data));
    }, []);

    return (
        <div>
            <h1>Customer Ticket Bookings</h1>

            <table>
                <thead>
                <tr>
                    <th>Ticket</th>
                    <th>Passenger</th>
                    <th>Email</th>
                    <th>Flight</th>
                    <th>Seat</th>
                    <th>Price</th>
                    <th>Payment</th>
                </tr>
                </thead>

                <tbody>
                {tickets.map((t) => (
                    <tr key={t.ticketId}>
                        <td>{t.ticketId}</td>
                        <td>{t.passengerName}</td>
                        <td>{t.passengerEmail}</td>
                        <td>{t.flightId} - {t.flightNo}</td>
                        <td>{t.seatNo}</td>
                        <td>{t.price}</td>
                        <td>{t.paymentStatus}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

function AdminInquiries() {
    const [items, setItems] = useState([]);
    const [reply, setReply] = useState({});

    const load = async () => {
        const res = await API.get("/admin/lost-items");
        setItems(res.data);
    };

    useEffect(() => {
        load();
    }, []);

    const sendReply = async (id) => {
        const current = reply[id];

        if (!current?.adminReply) {
            alert("Enter admin reply");
            return;
        }

        await API.put(`/admin/lost-items/${id}/reply`, {
            itemAvailable: current.itemAvailable === "true",
            adminReply: current.adminReply,
        });

        alert("Reply sent to customer email");
        load();
    };

    return (
        <div>
            <h1>Lost Item Inquiries</h1>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Flight</th>
                    <th>Date</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Description</th>
                    <th>Status</th>
                    <th>Reply</th>
                </tr>
                </thead>

                <tbody>
                {items.map((item) => (
                    <tr key={item.id}>
                        <td>{item.id}</td>
                        <td>{item.flightId}</td>
                        <td>{item.departureDate}</td>
                        <td>{item.fullName}</td>
                        <td>{item.email}</td>
                        <td>{item.itemDescription}</td>
                        <td>{item.status}</td>
                        <td>
                            <select
                                onChange={(e) =>
                                    setReply({
                                        ...reply,
                                        [item.id]: {
                                            ...reply[item.id],
                                            itemAvailable: e.target.value,
                                        },
                                    })
                                }
                            >
                                <option value="true">Available</option>
                                <option value="false">Not Available</option>
                            </select>

                            <textarea
                                placeholder="Write reply"
                                onChange={(e) =>
                                    setReply({
                                        ...reply,
                                        [item.id]: {
                                            ...reply[item.id],
                                            adminReply: e.target.value,
                                        },
                                    })
                                }
                            />

                            <button onClick={() => sendReply(item.id)}>Send Email</button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

function AdminEmergencies() {
    const [items, setItems] = useState([]);

    useEffect(() => {
        API.get("/admin/emergencies").then((res) => setItems(res.data));
    }, []);

    return (
        <div>
            <h1>Emergency Messages</h1>

            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Location</th>
                    <th>Message</th>
                    <th>Status</th>
                </tr>
                </thead>

                <tbody>
                {items.map((e) => (
                    <tr key={e.id}>
                        <td>{e.id}</td>
                        <td>{e.fullName}</td>
                        <td>{e.email}</td>
                        <td>{e.phone}</td>
                        <td>{e.location}</td>
                        <td>{e.message}</td>
                        <td>{e.status}</td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    );
}

function FlightTable({ flights }) {
    return (
        <table>
            <thead>
            <tr>
                <th>Flight ID</th>
                <th>Flight No</th>
                <th>Country</th>
                <th>Airline</th>
                <th>Route</th>
                <th>Status</th>
                <th>Type</th>
                <th>Transit</th>
            </tr>
            </thead>

            <tbody>
            {flights.map((f) => (
                <tr key={f.flightId}>
                    <td>{f.flightId}</td>
                    <td>{f.flightNo}</td>
                    <td>{f.country}</td>
                    <td>{f.airline}</td>
                    <td>{f.origin} to {f.destination}</td>
                    <td>{f.status}</td>
                    <td>{f.flightType}</td>
                    <td>{f.transitStop || "-"}</td>
                </tr>
            ))}
            </tbody>
        </table>
    );
}

export default App;
