let participantIndex = 0;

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
  participantRow.classList.add('participant-row', 'grid', 'grid-cols-2', 'gap-4', 'mb-4', 'p-4', 'rounded');
  participantRow.setAttribute('data-index', participantIndex);

  let packagesHtml = '';
  additionalPackages.forEach((pkg) => {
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
  const totalParticipants = rows.length;
  const totalParticipantPrice = totalParticipants * eventPrice;

  document.getElementById('participant-count').textContent = totalParticipants;
  document.getElementById('participant-price').textContent = totalParticipantPrice.toFixed(2) + '€';

  const packageCounts = {};
  let totalPackagesPrice = 0;

  document.querySelectorAll('.participant-row input[type="checkbox"]:checked').forEach((checkbox) => {
    const pkgId = checkbox.value;
    packageCounts[pkgId] = (packageCounts[pkgId] || 0) + 1;
  });

  const packageContainer = document.getElementById('package-summary-rows');
  packageContainer.innerHTML = '';
  Object.keys(packageCounts).forEach((pkgId) => {
    const pkg = additionalPackages.find((p) => p.id == pkgId);
    if (pkg) {
      const count = packageCounts[pkgId];
      const subtotal = count * pkg.price;
      totalPackagesPrice += subtotal;

      const rowHtml = `
        <div class="grid grid-cols-3 text-gray-700">
          <span>${pkg.name}</span>
          <span class="">${count} × ${pkg.price.toFixed(2)}€</span>
          <span class="text-right font-medium">${subtotal.toFixed(2)}€</span>
        </div>`;
      packageContainer.insertAdjacentHTML('beforeend', rowHtml);
    }
  });

  const totalPrice = totalParticipantPrice + totalPackagesPrice;
  const totalDisplay = document.getElementById('total-price');
  if (totalDisplay) totalDisplay.textContent = totalPrice.toFixed(2) + '€';
}
document.addEventListener('DOMContentLoaded', () => {
  if (existingParticipants && existingParticipants.length > 0) {
    existingParticipants.forEach((p) => addParticipant(p));
  } else {
    if (document.getElementById('participants-list')) {
      addParticipant();
    }
  }
});
