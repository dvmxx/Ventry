let participantIndex = 0;

// Participant section
const addBtn = document.getElementById('add-participant-btn');
if (addBtn) {
  addBtn.addEventListener('click', () => {
    addParticipant();
  });
}

function addParticipant(data = null) {
  const participantsList = document.getElementById('participants-list');
  if (!participantsList) return;

  const participantRow = document.createElement('div');
  participantRow.classList.add('participant-row', 'grid', 'grid-cols-2', 'gap-4', 'mb-4', 'p-4', 'border', 'rounded');
  participantRow.setAttribute('data-index', participantIndex);

  // Prepare packages HTML
  let packagesHtml = '';
  additionalPackages.forEach((pkg) => {
    // Check if this package was already selected (for session persistence)
    const isChecked = data && data.selectedPackages && data.selectedPackages.includes(pkg.id.toString()) ? 'checked' : '';

    packagesHtml += `
            <div class="flex items-center">
                <input type="checkbox" 
                       id="participant_${participantIndex}_package_${pkg.id}" 
                       name="participants[${participantIndex}].selectedPackages" 
                       value="${pkg.id}" 
                       ${isChecked}
                       onchange="calculateTotal()">
                <label for="participant_${participantIndex}_package_${pkg.id}" class="ml-2 text-sm">${pkg.name} (${pkg.price}€)</label>
            </div>`;
  });

  participantRow.innerHTML = `
        <div>
            <label class="block text-sm font-medium text-gray-700">First Name</label>
            <input type="text" name="participants[${participantIndex}].firstName" 
                   value="${data ? data.firstName : ''}" placeholder="John" required 
                   class="mt-1 block w-full rounded-md border-gray-300 shadow-sm">
        </div>
        <div>
            <label class="block text-sm font-medium text-gray-700">Last Name</label>
            <input type="text" name="participants[${participantIndex}].lastName" 
                   value="${data ? data.lastName : ''}" placeholder="Doe" required 
                   class="mt-1 block w-full rounded-md border-gray-300 shadow-sm">
        </div>
        <div class="col-span-2">
            <label class="block text-sm font-medium text-gray-700 mb-2">Additional Packages</label>
            <div class="grid grid-cols-2 gap-2">
                ${packagesHtml}
            </div>
        </div>
        <div class="col-span-2 flex justify-end">
            <button type="button" class="text-red-600 hover:text-red-800 text-sm font-semibold" onclick="removeParticipant(this)">
                Remove Participant
            </button>
        </div>
    `;

  participantsList.appendChild(participantRow);
  participantIndex++;
  calculateTotal();
}

function removeParticipant(button) {
  button.closest('.participant-row').remove();
  reindexParticipants();
  calculateTotal();
}

// Crucial for Spring: If a middle row is removed, indexes must be 0, 1, 2...
function reindexParticipants() {
  const rows = document.querySelectorAll('.participant-row');
  participantIndex = 0;
  rows.forEach((row) => {
    row.setAttribute('data-index', participantIndex);
    row.querySelectorAll('input').forEach((input) => {
      const name = input.getAttribute('name');
      if (name) {
        input.setAttribute('name', name.replace(/\[\d+\]/, `[${participantIndex}]`));
      }
    });
    participantIndex++;
  });
}

function calculateTotal() {
  const eventPriceElem = document.getElementById('eventPrice');
  if (!eventPriceElem) return;

  const eventPrice = parseFloat(eventPriceElem.value) || 0;
  const rows = document.querySelectorAll('.participant-row');
  let totalParticipants = rows.length;
  let totalParticipantPrice = totalParticipants * eventPrice;

  // Update Summary Widget
  const countElem = document.getElementById('participant-count');
  const priceElem = document.getElementById('participant-price');
  if (countElem) countElem.textContent = totalParticipants;
  if (priceElem) priceElem.textContent = totalParticipantPrice.toFixed(2) + '€';

  let totalPackagesPrice = 0;

  // Checkboxes inside participant rows
  document.querySelectorAll('.participant-row input[type="checkbox"]:checked').forEach((checkbox) => {
    const pkg = additionalPackages.find((p) => p.id == checkbox.value);
    if (pkg) totalPackagesPrice += pkg.price;
  });

  const totalPrice = totalParticipantPrice + totalPackagesPrice;
  const totalDisplay = document.getElementById('total-price');
  if (totalDisplay) totalDisplay.textContent = totalPrice.toFixed(2) + '€';
}

// Initialization Logic
document.addEventListener('DOMContentLoaded', () => {
  if (existingParticipants && existingParticipants.length > 0) {
    // Restore from session
    existingParticipants.forEach((p) => addParticipant(p));
  } else {
    // Fresh start
    if (document.getElementById('participants-list')) {
      addParticipant();
    }
  }
});
