const defaultLayers = [
  { src: 'https://i.ibb.co/9mHk68Gj/background.png', speedX: 0.03, speedY: 0.038, speedZ: 0, rotation: 0, zIndex: 1, initialTop: 'calc(50% - 50px)', initialLeft: 'calc(50% + 0px)', width: '3200px' },
  { src: 'https://i.ibb.co/DHhNwG0X/fog-7.png', speedX: 0.27, speedY: 0.32, speedZ: 0, rotation: 0, zIndex: 2, initialTop: 'calc(50% - 100px)', initialLeft: 'calc(50% + 300px)', width: '1900px' },
  { src: 'https://i.ibb.co/4gT3LR9K/mountain-10.png', speedX: 0.095, speedY: 0.005, speedZ: 0, rotation: 0, zIndex: 3, initialTop: 'calc(50% + 169px)', initialLeft: 'calc(50% + 330px)', width: '1200px' },
  { src: 'https://i.ibb.co/rW6cjXV/fog-6.png', speedX: 0.25, speedY: 0.28, speedZ: 0, rotation: 0, zIndex: 4, initialTop: 'calc(50% + 285px)', initialLeft: 'calc(50%)', width: '2200px', className: 'opacity-30' },
  { src: 'https://i.ibb.co/zHWDdxRR/mountain-9.png', speedX: 0.125, speedY: 0.155, speedZ: 0.15, rotation: 0.02, zIndex: 5, initialTop: 'calc(50% + 313px)', initialLeft: 'calc(50% - 557px)', width: '670px' },
  { src: 'https://i.ibb.co/jFSMJ2t/fog-5.png', speedX: 0.16, speedY: 0.105, speedZ: 0, rotation: 0, zIndex: 7, initialTop: 'calc(50% + 360px)', initialLeft: 'calc(50% + 40px)', width: '650px' },
  { src: 'https://i.ibb.co/Fq5CHqZ6/mountain-7.png', speedX: 0.1, speedY: 0.1, speedZ: 0, rotation: 0.09, zIndex: 19, initialTop: 'calc(50% + 223px)', initialLeft: 'calc(50% + 495px)', width: '738px' },
  { src: 'https://i.ibb.co/N2TjCDLQ/mountain-6.png', speedX: 0.065, speedY: 0.05, speedZ: 0.05, rotation: 0.12, zIndex: 18, initialTop: 'calc(50% + 120px)', initialLeft: 'calc(50% + 590px)', width: '408px' },
  { src: 'https://i.ibb.co/23Xc3QwX/fog-4.png', speedX: 0.135, speedY: 0.1, speedZ: 0, rotation: 0, zIndex: 11, initialTop: 'calc(50% + 223px)', initialLeft: 'calc(50% + 460px)', width: '590px', className: 'opacity-50' },
  { src: 'https://i.ibb.co/SSfDbsF/mountain-5.png', speedX: 0.08, speedY: 0.05, speedZ: 0.13, rotation: 0.1, zIndex: 12, initialTop: 'calc(50% + 320px)', initialLeft: 'calc(50% + 230px)', width: '725px' },
  { src: 'https://i.ibb.co/chZkMKzX/fog-3.png', speedX: 0.11, speedY: 0.018, speedZ: 0, rotation: 0, zIndex: 13, initialTop: 'calc(50% + 210px)', initialLeft: 'calc(50% + 5px)', width: '1600px' },
  { src: 'https://i.ibb.co/39PKgGNS/mountain-4.png', speedX: 0.059, speedY: 0.024, speedZ: 0.35, rotation: 0.14, zIndex: 15, initialTop: 'calc(50% + 196px)', initialLeft: 'calc(50% - 698px)', width: '1100px' },
  { src: 'https://i.ibb.co/rKHGSD9S/mountain-3.png', speedX: 0.04, speedY: 0.018, speedZ: 0.32, rotation: 0.05, zIndex: 20, initialTop: 'calc(50% - 20px)', initialLeft: 'calc(50% + 750px)', width: '630px' },
  { src: 'https://i.ibb.co/bj0s7gRP/fog-2.png', speedX: 0.15, speedY: 0.0115, speedZ: 0, rotation: 0, zIndex: 16, initialTop: 'calc(50% - 20px)', initialLeft: 'calc(50% + 698px)', width: '1100px' },
  { src: 'https://i.ibb.co/7tHMfwZH/mountain-2.png', speedX: 0.0235, speedY: 0.013, speedZ: 0.42, rotation: 0.15, zIndex: 17, initialTop: 'calc(50% + 256px)', initialLeft: 'calc(50% + 528px)', width: '800px' },
  { src: 'https://i.ibb.co/Knh5tBS/mountain-1.png', speedX: 0.027, speedY: 0.018, speedZ: 0.53, rotation: 0.2, zIndex: 18, initialTop: 'calc(50% + 196px)', initialLeft: 'calc(50% - 728px)', width: '1100px' },
  { src: 'https://i.ibb.co/Y41vTxSN/fog-1.png', speedX: 0.12, speedY: 0.01, speedZ: 0, rotation: 0, zIndex: 21, initialTop: 'calc(100% - 355px)', initialLeft: 'calc(50% + 100px)', width: '1900px', className: 'opacity-50' }
];

let layerElements = [];
let activeEventSource = null;

function initParallax() {
    const container = document.getElementById('parallax-container');
    
    // Inject images
    defaultLayers.forEach((layer, idx) => {
        const img = document.createElement('img');
        img.src = layer.src;
        img.className = `parallax-layer ${layer.className || ''}`;
        img.style.width = layer.width;
        img.style.top = layer.initialTop;
        img.style.left = layer.initialLeft;
        img.style.zIndex = layer.zIndex;
        img.style.transform = 'translate(-50%, -50%)';
        img.dataset.index = idx;
        
        container.appendChild(img);
        layerElements.push(img);
    });

    window.addEventListener('mousemove', (e) => {
        const xVal = e.clientX - window.innerWidth / 2;
        const yVal = e.clientY - window.innerHeight / 2;
        const rotateDeg = (xVal / (window.innerWidth / 2)) * 20;

        layerElements.forEach(el => {
            const index = parseInt(el.dataset.index);
            const layer = defaultLayers[index];
            
            const computedLeft = parseFloat(getComputedStyle(el).left.replace('px', ''));
            const isInLeft = computedLeft < window.innerWidth / 2 ? 1 : -1;
            const zValue = (e.clientX - computedLeft) * isInLeft * 0.1;

            el.style.transform = `perspective(2300px) translateZ(${zValue * layer.speedZ}px) rotateY(${rotateDeg * layer.rotation}deg) translateX(calc(-50% + ${-xVal * layer.speedX}px)) translateY(calc(-50% + ${yVal * layer.speedY}px))`;
        });
    });
}

document.addEventListener('DOMContentLoaded', () => {
    initParallax();
    fetchPipelines();
    
    // Tab Navigation Logic
    const tabs = ['pipelines', 'environments', 'settings'];
    tabs.forEach(tab => {
        document.getElementById(`nav-${tab}`).addEventListener('click', (e) => {
            // Update active nav styling
            tabs.forEach(t => document.getElementById(`nav-${t}`).classList.remove('active'));
            e.target.classList.add('active');
            
            // Hide all views, show targeted view
            tabs.forEach(t => document.getElementById(`view-${t}`).classList.add('hidden'));
            document.getElementById(`view-${tab}`).classList.remove('hidden');
        });
    });

    // Terminal controls
    const terminalOverlay = document.getElementById('terminal-overlay');
    document.getElementById('minimize-terminal').addEventListener('click', () => {
        terminalOverlay.classList.remove('active');
    });
    document.getElementById('close-terminal').addEventListener('click', () => {
        terminalOverlay.classList.remove('active');
        setTimeout(() => terminalOverlay.classList.add('hidden'), 500);
    });
});

async function fetchPipelines() {
    try {
        const response = await fetch('/api/pipelines');
        if (!response.ok) throw new Error('API down');
        const pipelines = await response.json();
        renderPipelines(pipelines);
    } catch (error) {
        console.warn('API not reachable, loading mock data...');
        const mockPipelines = [
            { id: 1, name: "CodeTiger-Prod-Deploy", description: "AutoRABIT style metadata deployment to production" },
            { id: 2, name: "Staging-Sync", description: "Syncs latest features to Staging Sandbox" }
        ];
        renderPipelines(mockPipelines);
    }
}

function renderPipelines(pipelines) {
    const container = document.getElementById('pipelines-container');
    container.innerHTML = '';
    
    pipelines.forEach(p => {
        const div = document.createElement('div');
        div.className = 'pipeline-card';
        div.innerHTML = `
            <h4>${p.name}</h4>
            <p>${p.description}</p>
            <div class="trigger-row">
                <span style="font-size: 0.8rem; color: var(--text-muted); font-family: var(--font-mono);">ID: ${p.id}</span>
                <button class="trigger-btn" onclick="triggerPipeline(${p.id}, '${p.name}')">Launch ➔</button>
            </div>
        `;
        container.appendChild(div);
    });
}

async function triggerPipeline(pipelineId, pipelineName) {
    document.getElementById('active-pipeline-name').innerText = pipelineName;
    const statusBadge = document.getElementById('active-pipeline-status');
    statusBadge.className = 'status-badge running';
    statusBadge.innerText = 'RUNNING';

    const terminalOverlay = document.getElementById('terminal-overlay');
    terminalOverlay.classList.remove('hidden');
    setTimeout(() => terminalOverlay.classList.add('active'), 50);

    const terminal = document.getElementById('terminal-output');
    terminal.innerHTML = `<div class="log-line system">> Initiating sequence for ${pipelineName}...</div>`;
    
    if (activeEventSource) {
        activeEventSource.close();
    }

    try {
        const response = await fetch(`/api/executions?pipelineId=${pipelineId}`, { method: 'POST' });
        if (!response.ok) throw new Error('API failed. Using Mock.');
        const execution = await response.json();
        
        activeEventSource = new EventSource(`/api/executions/${execution.id}/stream`);
        activeEventSource.onmessage = (e) => {
            const data = JSON.parse(e.data);
            appendLog(data.log);
            renderNodeGraph(data.stages);
            
            if (data.status === 'PASSED' || data.status === 'FAILED') {
                activeEventSource.close();
                statusBadge.className = `status-badge ${data.status.toLowerCase()}`;
                statusBadge.innerText = data.status;
            }
        };
    } catch (err) {
        console.warn('Falling back to mock execution...', err);
        runMockExecution(pipelineId);
    }
}

function renderNodeGraph(stages) {
    const container = document.getElementById('node-graph');
    if (!stages || stages.length === 0) return;
    
    container.innerHTML = '';
    
    stages.forEach((stage, index) => {
        const nodeWrapper = document.createElement('div');
        nodeWrapper.className = `graph-node-wrapper ${stage.status}`;
        
        let icon = '⧗';
        if (stage.status === 'RUNNING') icon = '⚙';
        else if (stage.status === 'PASSED') icon = '✓';
        else if (stage.status === 'FAILED') icon = '✕';
        
        nodeWrapper.innerHTML = `
            <div class="graph-node">${icon}</div>
            <div class="graph-node-label">${stage.name}</div>
        `;
        container.appendChild(nodeWrapper);
        
        if (index < stages.length - 1) {
            const edge = document.createElement('div');
            edge.className = `graph-edge ${stage.status.toLowerCase()}`;
            edge.innerHTML = `<div class="graph-edge-fill"></div>`;
            container.appendChild(edge);
        }
    });
}

function appendLog(message, type = 'info') {
    const terminal = document.getElementById('terminal-output');
    const line = document.createElement('div');
    line.className = `log-line ${type}`;
    line.textContent = message;
    terminal.appendChild(line);
    terminal.scrollTop = terminal.scrollHeight;
}

// -----------------------------------------------------
// MOCK SIMULATOR ENGINE 
// -----------------------------------------------------
function runMockExecution(pipelineId) {
    const terminal = document.getElementById('terminal-output');
    
    const stages = [
        { name: 'Build', status: 'QUEUED' },
        { name: 'Test', status: 'QUEUED' },
        { name: 'Deploy', status: 'QUEUED' }
    ];
    
    renderNodeGraph(stages);

    let stageIdx = 0;
    
    function runNextStage() {
        if (stageIdx >= stages.length) {
            const statusBadge = document.getElementById('active-pipeline-status');
            statusBadge.className = 'status-badge passed';
            statusBadge.innerText = 'PASSED';
            appendLog(`[SUCCESS] Pipeline executed successfully.`, 'success');
            return;
        }

        const stageName = stages[stageIdx].name;
        stages[stageIdx].status = 'RUNNING';
        renderNodeGraph(stages);
        appendLog(`> Starting ${stageName}...`, 'system');

        let step = 0;
        const totalSteps = 3;

        const interval = setInterval(() => {
            step++;
            appendLog(`[INFO] Executing step ${step}/${totalSteps} for ${stageName}`);
            
            if (step >= totalSteps) {
                clearInterval(interval);
                stages[stageIdx].status = 'PASSED';
                appendLog(`[INFO] Completed ${stageName}`);
                renderNodeGraph(stages);
                
                stageIdx++;
                setTimeout(runNextStage, 1000);
            }
        }, 800);
    }
    
    setTimeout(runNextStage, 1500);
}
