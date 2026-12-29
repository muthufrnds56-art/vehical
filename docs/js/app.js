const VEHICLES = [
    {
        id: 1,
        number: "KA-01-AB-1234",
        name: "Swift",
        brand: "Maruti",
        model: "VDI",
        type: "CAR",
        fuel: "DIESEL",
        transmission: "MANUAL",
        seats: 5,
        rentPerDay: 1500,
        securityDeposit: 3000,
        location: "Bangalore",
        description: "Compact and fuel-efficient hatchback perfect for city drives.",
        imageUrl: "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 2,
        number: "MH-02-CD-5678",
        name: "Creta",
        brand: "Hyundai",
        model: "SX",
        type: "SUV",
        fuel: "PETROL",
        transmission: "AUTOMATIC",
        seats: 5,
        rentPerDay: 2800,
        securityDeposit: 5000,
        location: "Mumbai",
        description: "Spacious SUV with premium comfort for family trips.",
        imageUrl: "https://images.unsplash.com/photo-1605559424843-9e4c228bf1c2?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 3,
        number: "DL-03-EF-9012",
        name: "City",
        brand: "Honda",
        model: "V CVT",
        type: "SEDAN",
        fuel: "PETROL",
        transmission: "AUTOMATIC",
        seats: 5,
        rentPerDay: 2200,
        securityDeposit: 4000,
        location: "Delhi",
        description: "Elegant sedan with smooth ride and excellent mileage.",
        imageUrl: "https://images.unsplash.com/photo-1619767886558-efdc259cde1a?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 4,
        number: "TN-04-GH-3456",
        name: "Royal Enfield",
        brand: "Royal Enfield",
        model: "Classic 350",
        type: "BIKE",
        fuel: "PETROL",
        transmission: "MANUAL",
        seats: 2,
        rentPerDay: 1200,
        securityDeposit: 2000,
        location: "Chennai",
        description: "Iconic cruiser bike for an unforgettable riding experience.",
        imageUrl: "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 5,
        number: "TS-05-IJ-7890",
        name: "Activa 6G",
        brand: "Honda",
        model: "Standard",
        type: "SCOOTER",
        fuel: "PETROL",
        transmission: "AUTOMATIC",
        seats: 2,
        rentPerDay: 600,
        securityDeposit: 1000,
        location: "Hyderabad",
        description: "Reliable and easy-to-ride scooter for daily commute.",
        imageUrl: "https://images.unsplash.com/photo-1571188654248-7a89213915f7?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 6,
        number: "GJ-06-KL-2345",
        name: "Innova Crysta",
        brand: "Toyota",
        model: "GX",
        type: "VAN",
        fuel: "DIESEL",
        transmission: "MANUAL",
        seats: 7,
        rentPerDay: 3500,
        securityDeposit: 6000,
        location: "Ahmedabad",
        description: "Premium MPV ideal for group travel and long journeys.",
        imageUrl: "https://images.unsplash.com/photo-1612825173281-9a193378527e?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 7,
        number: "RJ-07-MN-6789",
        name: "BMW 5 Series",
        brand: "BMW",
        model: "530i",
        type: "LUXURY",
        fuel: "PETROL",
        transmission: "AUTOMATIC",
        seats: 5,
        rentPerDay: 8000,
        securityDeposit: 15000,
        location: "Jaipur",
        description: "Luxury sedan with top-tier performance and comfort.",
        imageUrl: "https://images.unsplash.com/photo-1555215695-3004980ad54e?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 8,
        number: "KA-08-OP-0123",
        name: "Baleno",
        brand: "Maruti",
        model: "Alpha",
        type: "CAR",
        fuel: "PETROL",
        transmission: "MANUAL",
        seats: 5,
        rentPerDay: 1400,
        securityDeposit: 2500,
        location: "Bangalore",
        description: "Premium hatchback with stylish design and great features.",
        imageUrl: "https://images.unsplash.com/photo-1617469767053-d3b523a0b982?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 9,
        number: "MH-09-QR-4568",
        name: "Nexon",
        brand: "Tata",
        model: "XZ+",
        type: "SUV",
        fuel: "ELECTRIC",
        transmission: "AUTOMATIC",
        seats: 5,
        rentPerDay: 2500,
        securityDeposit: 4500,
        location: "Pune",
        description: "Electric SUV with zero emissions and modern technology.",
        imageUrl: "https://images.unsplash.com/photo-1560958089-b8a1929cea89?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 10,
        number: "DL-10-ST-8901",
        name: "Dzire",
        brand: "Maruti",
        model: "VXI",
        type: "SEDAN",
        fuel: "CNG",
        transmission: "MANUAL",
        seats: 5,
        rentPerDay: 1300,
        securityDeposit: 2500,
        location: "Delhi",
        description: "CNG sedan offering excellent fuel economy for budget travelers.",
        imageUrl: "https://images.unsplash.com/photo-1603584173870-7f23fdae1b7a?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 11,
        number: "TN-11-UV-2346",
        name: "KTM Duke",
        brand: "KTM",
        model: "200",
        type: "BIKE",
        fuel: "PETROL",
        transmission: "MANUAL",
        seats: 2,
        rentPerDay: 1000,
        securityDeposit: 2000,
        location: "Chennai",
        description: "Sporty bike with aggressive styling and thrilling performance.",
        imageUrl: "https://images.unsplash.com/photo-1568772585407-9361f9bf3a87?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 12,
        number: "TS-12-WX-6780",
        name: "TVS Jupiter",
        brand: "TVS",
        model: "125",
        type: "SCOOTER",
        fuel: "PETROL",
        transmission: "AUTOMATIC",
        seats: 2,
        rentPerDay: 550,
        securityDeposit: 1000,
        location: "Hyderabad",
        description: "Comfortable scooter with excellent mileage and storage space.",
        imageUrl: "https://images.unsplash.com/photo-1616348436168-de43ad0db179?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 13,
        number: "GJ-13-YZ-0124",
        name: "Fortuner",
        brand: "Toyota",
        model: "Legender",
        type: "SUV",
        fuel: "DIESEL",
        transmission: "AUTOMATIC",
        seats: 7,
        rentPerDay: 4500,
        securityDeposit: 8000,
        location: "Ahmedabad",
        description: "Powerful SUV built for adventure and off-road capability.",
        imageUrl: "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 14,
        number: "RJ-14-AB-4579",
        name: "Mercedes E-Class",
        brand: "Mercedes",
        model: "E200",
        type: "LUXURY",
        fuel: "PETROL",
        transmission: "AUTOMATIC",
        seats: 5,
        rentPerDay: 10000,
        securityDeposit: 20000,
        location: "Jaipur",
        description: "Premium luxury sedan with unmatched elegance and technology.",
        imageUrl: "https://images.unsplash.com/photo-1618843479313-40f8afb4b4d8?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    },
    {
        id: 15,
        number: "KA-15-CD-8902",
        name: "Ertiga",
        brand: "Maruti",
        model: "ZXI",
        type: "VAN",
        fuel: "PETROL",
        transmission: "MANUAL",
        seats: 7,
        rentPerDay: 2500,
        securityDeposit: 4000,
        location: "Bangalore",
        description: "Family MPV with comfortable seating and ample boot space.",
        imageUrl: "https://images.unsplash.com/photo-1549399542-7e3f8b79c341?auto=format&fit=crop&w=800&q=80",
        status: "AVAILABLE"
    }
];

let selectedVehicle = null;
let vehicleModal = null;

function createVehicleCard(vehicle, compact) {
    const col = document.createElement('div');
    col.className = 'col-md-4';

    const badges = compact
        ? `<span class="badge bg-secondary me-1">${vehicle.type}</span>
           <span class="badge bg-info">${vehicle.fuel}</span>`
        : `<span class="badge bg-secondary me-1">${vehicle.type}</span>
           <span class="badge bg-info me-1">${vehicle.fuel}</span>
           <span class="badge bg-warning text-dark">${vehicle.transmission}</span>`;

    const extraInfo = compact
        ? ''
        : `<p class="text-muted small mb-1">${vehicle.brand} ${vehicle.model} &middot; <i class="bi bi-geo-alt"></i> ${vehicle.location}</p>`;

    const footerHtml = compact
        ? `<button type="button" class="btn btn-outline-primary btn-sm" onclick="openVehicleModal(${vehicle.id})">View Details</button>`
        : `<div class="card-footer bg-transparent d-flex gap-2">
               <button type="button" class="btn btn-outline-primary btn-sm" onclick="openVehicleModal(${vehicle.id})">View Details</button>
               <button type="button" class="btn btn-primary btn-sm" onclick="openVehicleModal(${vehicle.id}, true)">Calculate &amp; Book</button>
           </div>`;

    const statusBadge = compact
        ? ''
        : `<span class="badge bg-success">${vehicle.status}</span>`;

    if (compact) {
        col.innerHTML = `
            <div class="card h-100 shadow-sm">
                <img src="${vehicle.imageUrl}" class="card-img-top" alt="${vehicle.name}" loading="lazy">
                <div class="card-body">
                    <h5 class="card-title">${vehicle.name}</h5>
                    <p class="text-muted mb-2">${badges}</p>
                    <p class="fw-bold text-primary mb-2">
                        <i class="bi bi-currency-rupee"></i>${vehicle.rentPerDay.toLocaleString('en-IN')}/day
                    </p>
                    ${footerHtml}
                </div>
            </div>
        `;
    } else {
        col.innerHTML = `
            <div class="card h-100 shadow-sm">
                <img src="${vehicle.imageUrl}" class="card-img-top" alt="${vehicle.name}" loading="lazy">
                <div class="card-body">
                    <h5 class="card-title">${vehicle.name}</h5>
                    ${extraInfo}
                    <div class="mb-2">${badges}</div>
                    <p class="fw-bold text-primary mb-2">
                        <i class="bi bi-currency-rupee"></i>${vehicle.rentPerDay.toLocaleString('en-IN')}/day
                    </p>
                    ${statusBadge}
                </div>
                ${footerHtml}
            </div>
        `;
    }

    return col;
}

function renderFeatured() {
    const grid = document.getElementById('featuredGrid');
    grid.innerHTML = '';
    VEHICLES.slice(0, 6).forEach(v => grid.appendChild(createVehicleCard(v, true)));
}

function populateLocations() {
    const select = document.getElementById('filterLocation');
    const locations = [...new Set(VEHICLES.map(v => v.location))].sort();
    locations.forEach(loc => {
        const option = document.createElement('option');
        option.value = loc;
        option.textContent = loc;
        select.appendChild(option);
    });
}

function filterVehicles() {
    const q = document.getElementById('filterQuery').value.trim().toLowerCase();
    const type = document.getElementById('filterType').value;
    const fuel = document.getElementById('filterFuel').value;
    const transmission = document.getElementById('filterTransmission').value;
    const location = document.getElementById('filterLocation').value;
    const minPriceVal = document.getElementById('filterMinPrice').value;
    const maxPriceVal = document.getElementById('filterMaxPrice').value;

    const minPrice = minPriceVal ? parseFloat(minPriceVal) : null;
    const maxPrice = maxPriceVal ? parseFloat(maxPriceVal) : null;

    const filtered = VEHICLES.filter(v => {
        if (q) {
            const haystack = `${v.name} ${v.brand} ${v.model} ${v.location}`.toLowerCase();
            if (!haystack.includes(q)) return false;
        }
        if (type && v.type !== type) return false;
        if (fuel && v.fuel !== fuel) return false;
        if (transmission && v.transmission !== transmission) return false;
        if (location && v.location !== location) return false;
        if (minPrice !== null && v.rentPerDay < minPrice) return false;
        if (maxPrice !== null && v.rentPerDay > maxPrice) return false;
        return true;
    });

    const grid = document.getElementById('vehiclesGrid');
    const empty = document.getElementById('noResults');
    const count = document.getElementById('resultsCount');

    grid.innerHTML = '';
    count.textContent = `Showing ${filtered.length} of ${VEHICLES.length} vehicles`;

    if (filtered.length === 0) {
        empty.classList.remove('d-none');
    } else {
        empty.classList.add('d-none');
        filtered.forEach(v => grid.appendChild(createVehicleCard(v, false)));
    }
}

function resetFilters() {
    document.getElementById('filterForm').reset();
    filterVehicles();
}

function openVehicleModal(id, focusDates) {
    selectedVehicle = VEHICLES.find(v => v.id === id);
    if (!selectedVehicle) return;

    document.getElementById('modalVehicleName').textContent = selectedVehicle.name;
    document.getElementById('modalVehicleSubtitle').textContent = `${selectedVehicle.brand} ${selectedVehicle.model} (${selectedVehicle.number})`;
    document.getElementById('modalVehicleImage').src = selectedVehicle.imageUrl;
    document.getElementById('modalVehicleImage').alt = selectedVehicle.name;
    document.getElementById('modalDescription').textContent = selectedVehicle.description;
    document.getElementById('modalRent').textContent = selectedVehicle.rentPerDay.toLocaleString('en-IN');
    document.getElementById('modalType').textContent = selectedVehicle.type;
    document.getElementById('modalFuel').textContent = selectedVehicle.fuel;
    document.getElementById('modalTransmission').textContent = selectedVehicle.transmission;
    document.getElementById('modalSeats').textContent = selectedVehicle.seats;
    document.getElementById('modalLocation').textContent = selectedVehicle.location;
    document.getElementById('modalDeposit').textContent = selectedVehicle.securityDeposit.toLocaleString('en-IN');
    document.getElementById('bookingFeedback').innerHTML = '';

    const today = new Date();
    const tomorrow = new Date(today);
    tomorrow.setDate(today.getDate() + 1);
    const threeDays = new Date(today);
    threeDays.setDate(today.getDate() + 3);

    const pickupInput = document.getElementById('pickupDate');
    const returnInput = document.getElementById('returnDate');
    const fmt = d => d.toISOString().split('T')[0];

    pickupInput.min = fmt(today);
    returnInput.min = fmt(tomorrow);
    if (!pickupInput.value) pickupInput.value = fmt(tomorrow);
    if (!returnInput.value) returnInput.value = fmt(threeDays);

    calculateRent();
    vehicleModal.show();

    if (focusDates) {
        setTimeout(() => pickupInput.focus(), 300);
    }
}

function calculateRent() {
    if (!selectedVehicle) return;
    const pickupInput = document.getElementById('pickupDate');
    const returnInput = document.getElementById('returnDate');
    const display = document.getElementById('priceDisplay');

    if (!pickupInput.value || !returnInput.value) {
        display.innerHTML = '';
        return;
    }

    const pickup = new Date(pickupInput.value);
    const ret = new Date(returnInput.value);
    const days = Math.ceil((ret - pickup) / (1000 * 60 * 60 * 24));

    if (days <= 0) {
        display.innerHTML = `<div class="alert alert-warning mb-0">Return date must be after pickup date.</div>`;
        return;
    }

    const base = selectedVehicle.rentPerDay * days;
    const discount = days >= 7 ? base * 0.10 : 0;
    const taxable = base - discount;
    const tax = taxable * 0.18;
    const deposit = selectedVehicle.securityDeposit;
    const total = taxable + tax + deposit;

    display.innerHTML = `
        <div class="alert alert-info mb-0">
            <div class="row"><div class="col-6">Rental Days:</div><div class="col-6 text-end fw-bold">${days}</div></div>
            <div class="row"><div class="col-6">Base Rent:</div><div class="col-6 text-end">&#8377;${base.toFixed(2)}</div></div>
            <div class="row"><div class="col-6">Discount (7+ days 10%):</div><div class="col-6 text-end text-success">-&#8377;${discount.toFixed(2)}</div></div>
            <div class="row"><div class="col-6">Tax (18%):</div><div class="col-6 text-end">&#8377;${tax.toFixed(2)}</div></div>
            <div class="row"><div class="col-6">Security Deposit:</div><div class="col-6 text-end">&#8377;${deposit.toFixed(2)}</div></div>
            <hr class="my-2">
            <div class="row"><div class="col-6 fw-bold">Estimated Total:</div><div class="col-6 text-end fw-bold">&#8377;${total.toFixed(2)}</div></div>
        </div>
    `;
}

function simulateBooking() {
    if (!selectedVehicle) return;
    const feedback = document.getElementById('bookingFeedback');
    feedback.innerHTML = `
        <div class="alert alert-success alert-dismissible fade show mb-0 mt-3" role="alert">
            <i class="bi bi-check-circle me-2"></i>
            <strong>Preview Notice:</strong> Booking simulation for <strong>${selectedVehicle.name}</strong> is ready. Run the Spring Boot app locally to persist bookings, payments, and invoices.
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    `;
}

function submitContactForm(event) {
    event.preventDefault();
    const feedback = document.getElementById('contactFeedback');
    feedback.innerHTML = `
        <div class="alert alert-success mt-3 mb-0">
            <i class="bi bi-check-circle me-2"></i>Thank you for your message! (Static preview mode — no data is sent to a server.)
        </div>
    `;
    event.target.reset();
}

document.addEventListener('DOMContentLoaded', () => {
    vehicleModal = new bootstrap.Modal(document.getElementById('vehicleModal'));
    renderFeatured();
    populateLocations();
    filterVehicles();

    document.getElementById('filterForm').addEventListener('submit', e => {
        e.preventDefault();
        filterVehicles();
    });
    ['filterQuery', 'filterType', 'filterFuel', 'filterTransmission', 'filterLocation', 'filterMinPrice', 'filterMaxPrice'].forEach(id => {
        const el = document.getElementById(id);
        el.addEventListener('input', filterVehicles);
        el.addEventListener('change', filterVehicles);
    });
    document.getElementById('pickupDate').addEventListener('change', calculateRent);
    document.getElementById('returnDate').addEventListener('change', calculateRent);
    document.getElementById('contactForm').addEventListener('submit', submitContactForm);
});
