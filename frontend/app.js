const stateMap = {
  PATROL: "PATRULLA",
  CHASE: "PERSECUCION",
  ATTACK: "ATAQUE",
  FLEE: "HUIDA"
};

const ui = {
  tick: document.getElementById("tick"),
  enemyState: document.getElementById("enemyState"),
  enemyHealth: document.getElementById("enemyHealth"),
  playerHealth: document.getElementById("playerHealth"),
  distance: document.getElementById("distance"),
  enemyPos: document.getElementById("enemyPos"),
  playerPos: document.getElementById("playerPos"),
  flow: {
    PATROL: document.getElementById("statePatrol"),
    CHASE: document.getElementById("stateChase"),
    ATTACK: document.getElementById("stateAttack"),
    FLEE: document.getElementById("stateFlee")
  }
};

async function loadStatus() {
  const response = await fetch("/api/status");
  const data = await response.json();
  render(data);
}

async function executeAction(type) {
  const response = await fetch(`/api/action?type=${encodeURIComponent(type)}`, {
    method: "POST"
  });
  const data = await response.json();
  render(data);
}

function render(data) {
  ui.tick.textContent = data.tick;
  ui.enemyState.textContent = stateMap[data.enemyState] || data.enemyState;
  ui.enemyHealth.textContent = `${data.enemyHealth} / ${data.enemyMaxHealth}`;
  ui.playerHealth.textContent = `${data.playerHealth} / 100`;
  ui.distance.textContent = `${data.distance.toFixed(1)} unidades`;
  ui.enemyPos.textContent = `(${data.enemyX.toFixed(1)}, ${data.enemyY.toFixed(1)})`;
  ui.playerPos.textContent = `(${data.playerX.toFixed(1)}, ${data.playerY.toFixed(1)})`;

  Object.entries(ui.flow).forEach(([key, element]) => {
    element.classList.toggle("active", key === data.enemyState);
  });
}

document.querySelectorAll("button[data-action]").forEach((button) => {
  button.addEventListener("click", () => executeAction(button.dataset.action));
});

loadStatus();
