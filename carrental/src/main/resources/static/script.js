
const API_URL = "http://localhost:7779/api";

const carList = document.getElementById("carList");
const carSelect = document.getElementById("carId");
const bookingForm = document.getElementById("bookingForm");
const bookingMessage = document.getElementById("bookingMessage");

// Load cars from the Spring Boot backend
async function loadCars() {
    carList.innerHTML = "<p class='loading'>Loading cars...</p>";

    try {
        const response = await fetch(`${API_URL}/cars`);

        if (!response.ok) {
            throw new Error("Unable to load cars from the server.");
        }

        const cars = await response.json();

        carList.innerHTML = "";
        carSelect.innerHTML = '<option value="">Select a car</option>';

        if (cars.length === 0) {
            carList.innerHTML = "<p>No cars found.</p>";
            return;
        }

        cars.forEach(car => {
            const isAvailable =
                String(car.status).toUpperCase() === "AVAILABLE";

            const card = document.createElement("div");
            card.className = "car-card";

            const image = document.createElement("div");
            image.className = "car-image";
            image.textContent = "🚘";

            const details = document.createElement("div");
            details.className = "car-details";

            const title = document.createElement("h3");
            title.textContent = `${car.brand} ${car.model}`;

            const fuel = document.createElement("p");
            fuel.textContent = `Fuel: ${car.fuelType}`;

            const seats = document.createElement("p");
            seats.textContent = `Seating Capacity: ${car.seatingCapacity}`;

            const price = document.createElement("p");
            price.className = "car-price";
            price.textContent = `₹${car.pricePerDay} / day`;

            const status = document.createElement("span");
            status.className = isAvailable
                ? "car-status"
                : "car-status unavailable";
            status.textContent = car.status;

            details.append(title, fuel, seats, price, status);

            if (isAvailable) {
                const button = document.createElement("button");
                button.type = "button";
                button.className = "primary-button car-book-button";
                button.textContent = "Book This Car";

                button.addEventListener("click", () => {
                    carSelect.value = String(car.id);
                    document.getElementById("booking").scrollIntoView({
                        behavior: "smooth"
                    });
                });

                details.appendChild(button);

                const option = document.createElement("option");
                option.value = car.id;
                option.textContent =
                    `${car.brand} ${car.model} - ₹${car.pricePerDay}/day`;

                carSelect.appendChild(option);
            }

            card.append(image, details);
            carList.appendChild(card);
        });

    } catch (error) {
        carList.innerHTML =
            "<p class='loading'>Could not load cars. Check the server and CORS settings.</p>";

        console.error("Car loading error:", error);
    }
}

// Submit a booking
bookingForm.addEventListener("submit", async function (event) {
    event.preventDefault();

    const customerName =
        document.getElementById("customerName").value.trim();
    const carId = carSelect.value;
    const startDate = document.getElementById("startDate").value;
    const endDate = document.getElementById("endDate").value;

    if (!customerName || !carId || !startDate || !endDate) {
        bookingMessage.textContent = "Please complete all fields.";
        return;
    }

    const today = new Date();
    const localToday = [
        today.getFullYear(),
        String(today.getMonth() + 1).padStart(2, "0"),
        String(today.getDate()).padStart(2, "0")
    ].join("-");

    if (startDate < localToday) {
        bookingMessage.textContent = "Pickup date cannot be in the past.";
        return;
    }

    if (endDate <= startDate) {
        bookingMessage.textContent =
            "Return date must be after pickup date.";
        return;
    }

    const booking = {
        customerName: customerName,
        startDate: startDate,
        endDate: endDate
    };

    bookingMessage.textContent = "Submitting your booking...";

    try {
        const response = await fetch(`${API_URL}/bookings/${carId}`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(booking)
        });

        const result = await response.json();

        if (!response.ok) {
            throw new Error(
                result.message || "Booking failed. Please check your details."
            );
        }

        bookingMessage.textContent =
            `Booking confirmed! Booking ID: ${result.id}. ` +
            `Total price: ₹${result.totalPrice}.`;

        bookingForm.reset();

    } catch (error) {
        bookingMessage.textContent = error.message;
        console.error("Booking error:", error);
    }
});

// Set the minimum pickup and return dates
const today = new Date();

const localToday = [
    today.getFullYear(),
    String(today.getMonth() + 1).padStart(2, "0"),
    String(today.getDate()).padStart(2, "0")
].join("-");

document.getElementById("startDate").min = localToday;
document.getElementById("endDate").min = localToday;

// Load cars when the page opens
loadCars();

