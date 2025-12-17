const additionalPackages = /*[[${additionalPackages}]]*/ [];
let participantIndex = 0;

// Step switching
showStep = (stepNumber) => {
  document.querySelectorAll('div[id^="step-"]').forEach((sec) => {
    sec.classList.add('hidden');
  });
  document.getElementById('step-' + stepNumber).classList.remove('hidden');
};

// Paricipant section
document.getElementById('add-participant-btn').addEventListener('click', () => {
  addParticipant();
});

function addParticipant() {
  const participantsList = document.getElementById('participants-list');
  const participantRow = document.createElement('div');
  participantRow.classList.add('participant-row', 'grid', 'grid-cols-2', 'gap-4', 'mb-4');
  participantRow.setAttribute('data-index', participantIndex);

  let packagesHtml = '';
  additionalPackages.forEach((pkg) => {
    packagesHtml += `
                        <div class="flex items-center">
                            <input type="checkbox" id="participant_${participantIndex}_package_${pkg.id}" name="participants[${participantIndex}].selectedPackages" value="${pkg.id}" onchange="calculateTotal()">
                            <label for="participant_${participantIndex}_package_${pkg.id}" class="ml-2">${pkg.name} (${pkg.price}€)</label>
                        </div>
                    `;
  });

  participantRow.innerHTML = `
                    <div>
                        <label>First Name</label>
                        <input type="text" name="participants[${participantIndex}].firstName" placeholder="John" required>
                    </div>
                    <div>
                        <label>Last Name</label>
                        <input type="text" name="participants[${participantIndex}].lastName" placeholder="Doe" required>
                    </div>
                    <div class="col-span-2">
                        <label>Additional Packages</label>
                        <div class="grid grid-cols-2 gap-2">
                            ${packagesHtml}
                        </div>
                    </div>
                    <div class="col-span-2 flex justify-end">
                        <button type="button" class="btn btn-sm btn-outline-danger" onclick="removeParticipant(this)">
                            Remove
                        </button>
                    </div>
                `;

  participantsList.appendChild(participantRow);
  participantIndex++;
  calculateTotal();
}

function removeParticipant(button) {
  button.closest('.participant-row').remove();
  calculateTotal();
}

function calculateTotal() {
  const eventPrice = parseFloat(document.getElementById('eventPrice').value) || 0;
  let totalParticipants = document.querySelectorAll('.participant-row').length;
  let totalParticipantPrice = totalParticipants * eventPrice;

  document.getElementById('participant-count').textContent = totalParticipants;
  document.getElementById('participant-price').textContent = totalParticipantPrice.toFixed(2) + '€';

  let totalPackagesPrice = 0;

  // Additional packages
  document.querySelectorAll('input[type="checkbox"][id^="package_"]').forEach((checkbox) => {
    const pkgId = checkbox.value;
    const pkgPriceElement = document.getElementById(`package_price_${pkgId}`);
    const pkg = additionalPackages.find((p) => p.id == pkgId);
    if (checkbox.checked) {
      totalPackagesPrice += pkg.price;
      pkgPriceElement.textContent = pkg.price.toFixed(2) + '€';
    } else {
      pkgPriceElement.textContent = '0.00€';
    }
  });

  document.querySelectorAll('input[type="checkbox"][id^="participant_"]').forEach((checkbox) => {
    if (checkbox.checked) {
      const pkgId = checkbox.value;
      const pkg = additionalPackages.find((p) => p.id == pkgId);
      totalPackagesPrice += pkg.price;
    }
  });

  const totalPrice = totalParticipantPrice + totalPackagesPrice;
  document.getElementById('total-price').textContent = totalPrice.toFixed(2) + '€';
}

// Add one participant by default
addParticipant();
// Show step one by default
showStep(1);
