-- REAL PROJECTS — Dulmina Hasith
-- Do NOT invent or modify any field. These are sourced from the real portfolio.
-- status: 'in-progress', 'active', 'completed' — add this column if it doesn't exist.

INSERT INTO projects (title, description, tech_stack, github_url, live_url, featured) VALUES 

('SentinelX',
 'Linux-based real-time network monitoring tool with a GUI interface. Detects suspicious activities through automated log analysis, anomaly detection, and alerts users to potential threats for immediate action.',
 'Python, Linux, Systemd, Bash, Regex',
 'https://github.com/GGdulmina/sentinelx',
 '',
 true),

('Retro Chess Engine',
 'Browser-based chess game featuring a minimax AI with alpha-beta pruning. Supports three difficulty levels with a custom flying-piece animation system and retro aesthetic — fully playable in the browser with no dependencies.',
 'JavaScript, HTML/CSS, Minimax AI, Alpha-Beta Pruning',
 '',
 'https://ggdulmina.github.io/retro_chess/',
 true),

('CTF Exploit Scripts & Writeups',
 'Collection of custom scripts and documented writeups from OverTheWire Bandit and various CTF challenges. Covers file encoding/decoding chains, compression analysis, SSH privilege escalation, and scripted reconnaissance workflows.',
 'Bash, Python, OverTheWire, CTF',
 'https://github.com/GGdulmina/ctf-exploit-scripts-writeups',
 '',
 true),

('GenAI-Inventory',
 'A full-stack smart inventory management system built using Java JSP/Servlets with a Python Flask AI microservice and MySQL backend. Handles authentication, inventory tracking, sales management, and reporting. AI layer provides restocking recommendations and sales trend analysis via REST APIs.',
 'Java (JSP/Servlets), Python (Flask API), MySQL',
 'https://github.com/GGdulmina/GenAI-Inventory',
 '',
 false);
