document.addEventListener('DOMContentLoaded', function() {
    const alerts = document.querySelectorAll('.alert:not(.alert-permanent)');
    alerts.forEach(function(alert) {
        setTimeout(function() {
            const bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        }, 5000);
    });

    const dateInputs = document.querySelectorAll('input[type="date"]');
    dateInputs.forEach(function(input) {
        if (!input.value) {
            const today = new Date().toISOString().split('T')[0];
            input.min = today;
        }
    });

    const confirmButtons = document.querySelectorAll('[data-confirm]');
    confirmButtons.forEach(function(button) {
        button.addEventListener('click', function(e) {
            if (!confirm(button.dataset.confirm)) {
                e.preventDefault();
            }
        });
    });
});

function calculateRent() {
    const pickupInput = document.getElementById('pickupDate');
    const returnInput = document.getElementById('returnDate');
    const rentPerDay = parseFloat(document.getElementById('rentPerDay')?.value || 0);

    if (pickupInput && returnInput && pickupInput.value && returnInput.value) {
        const pickup = new Date(pickupInput.value);
        const ret = new Date(returnInput.value);
        const days = Math.ceil((ret - pickup) / (1000 * 60 * 60 * 24));

        if (days > 0) {
            const base = rentPerDay * days;
            const discount = days >= 7 ? base * 0.10 : 0;
            const taxable = base - discount;
            const tax = taxable * 0.18;
            const deposit = parseFloat(document.getElementById('securityDeposit')?.value || 0);
            const total = taxable + tax + deposit;

            const display = document.getElementById('priceDisplay');
            if (display) {
                display.innerHTML = `
                    <div class="alert alert-info">
                        <div class="row"><div class="col-6">Rental Days:</div><div class="col-6 text-end fw-bold">${days}</div></div>
                        <div class="row"><div class="col-6">Base Rent:</div><div class="col-6 text-end">₹${base.toFixed(2)}</div></div>
                        <div class="row"><div class="col-6">Discount:</div><div class="col-6 text-end text-success">-₹${discount.toFixed(2)}</div></div>
                        <div class="row"><div class="col-6">Tax (18%):</div><div class="col-6 text-end">₹${tax.toFixed(2)}</div></div>
                        <div class="row"><div class="col-6">Security Deposit:</div><div class="col-6 text-end">₹${deposit.toFixed(2)}</div></div>
                        <hr><div class="row"><div class="col-6 fw-bold">Total:</div><div class="col-6 text-end fw-bold">₹${total.toFixed(2)}</div></div>
                    </div>
                `;
            }
        }
    }
}
