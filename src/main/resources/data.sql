-- REAL PROJECTS — Dulmina Hasith
-- Do NOT invent or modify any field. These are sourced from the real portfolio.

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

-- ACADEMICS
INSERT INTO academics (title, description, institution, academic_year, field, type, tags, link) VALUES 
('Exploring Research Trends and Innovations in Explainable Artificial Intelligence (XAI) for Oncology Medical Imaging',
 'A systematic literature review analysing six high-impact studies on XAI in cancer diagnostics. Covers Vision Mamba architectures, Knowledge Distillation, SHAP-based explainability, and multimodal prognostic modelling.',
 'SLIATE',
 '2024',
 'Artificial Intelligence',
 'Research Paper',
 'XAI, Deep Learning, Medical Imaging, Literature Review',
 'https://drive.google.com/file/d/1YvdVs6-kiWfzJdpDk3RUKuTLSV9aVV7G/view?usp=drive_link'),

('ATI-Badulla Web Portal (Java JSP/Servlet-Based CMS System)',
 'Full-stack academic web application using Java Servlets and JSP with MySQL integration. Public-facing institutional website and secure admin dashboard with dynamic notices, image gallery management, course publishing, student results, and session-based authentication.',
 'SLIATE',
 '2026',
 'Full-Stack Java Web Development',
 'Academic Project',
 'Java Servlets, JSP, MySQL, JDBC, Apache Tomcat, Bootstrap 5, MVC Architecture',
 'https://github.com/GGdulmina/ATI-Badulla-Portal');

-- EXPERIENCES
INSERT INTO experiences (role, company, duration, description) VALUES
('IT Lab Assistant',
 'B/Dharmapala Maha Vidyalaya · Bandarawela',
 '2019 – 2022',
 'Supported daily ICT lab operations including system setup, maintenance, and student assistance. Troubleshot hardware/software issues and ensured smooth lab functionality.'),

('IT Lab Assistant',
 'SLIATE (Sri Lanka Institute of Advanced Technological Education) · Badulla',
 '2024 – PRESENT',
 'Responsible for maintaining 30+ computer systems in a structured academic lab. System availability, hardware/software troubleshooting, user support, and basic network support.'),

('Cybersecurity Trainee',
 'TryHackMe & Hack The Box · Self-directed',
 '2025 – PRESENT',
 'Structured hands-on labs in penetration testing, vulnerability assessment, privilege escalation, and digital forensics. Python and Bash recon automation. Completed OverTheWire Bandit wargame series.'),

('Security Projects Developer',
 'Personal & GitHub Projects',
 '2026 – PRESENT',
 'Developing SentinelX — a Linux-based real-time intrusion detection and log monitoring tool with automated log parsing, anomaly detection, and a clean GUI interface.');

-- SKILLS
INSERT INTO skills (name, category, icon_class) VALUES
('Linux CLI', 'LINUX & SYSTEMS', 'devicon-linux-plain'),
('SSH Management', 'LINUX & SYSTEMS', 'devicon-ssh-original'),
('Bash Scripting', 'LINUX & SYSTEMS', 'devicon-bash-plain'),
('System Troubleshooting', 'LINUX & SYSTEMS', 'devicon-linux-plain'),

('CTF / Wargames', 'CYBERSECURITY', 'devicon-akka-plain'),
('Penetration Testing', 'CYBERSECURITY', 'devicon-kalilinux-original colored'),
('Log Analysis', 'CYBERSECURITY', 'devicon-kalilinux-original colored'),
('Security Monitoring', 'CYBERSECURITY', 'devicon-kalilinux-original colored'),

('Nmap', 'TOOLS & PLATFORMS', 'devicon-kalilinux-original colored'),
('Wireshark', 'TOOLS & PLATFORMS', 'devicon-kalilinux-original colored'),
('Wazuh', 'TOOLS & PLATFORMS', 'devicon-kalilinux-original colored'),
('Fail2Ban', 'TOOLS & PLATFORMS', 'devicon-kalilinux-original colored'),
('TryHackMe', 'TOOLS & PLATFORMS', 'devicon-kalilinux-original colored'),
('HackTheBox', 'TOOLS & PLATFORMS', 'devicon-kalilinux-original colored'),
('Git & GitHub', 'TOOLS & PLATFORMS', 'devicon-git-plain colored'),

('Python', 'PROGRAMMING & AUTOMATION', 'devicon-python-plain colored'),
('Bash', 'PROGRAMMING & AUTOMATION', 'devicon-bash-plain'),
('Flask API', 'PROGRAMMING & AUTOMATION', 'devicon-python-plain colored'),
('Regex', 'PROGRAMMING & AUTOMATION', 'devicon-python-plain colored'),
('Java', 'PROGRAMMING & AUTOMATION', 'devicon-java-plain colored'),
('Js', 'PROGRAMMING & AUTOMATION', 'devicon-javascript-plain colored'),
('C#', 'PROGRAMMING & AUTOMATION', 'devicon-csharp-plain colored');

-- CERTIFICATES
INSERT INTO certificates (title, issuer, status, verification_url) VALUES
('Pre-Security Path', 'TryHackMe', 'AQUIRED', 'https://tryhackme.com/path/pre-security'),
('Cisco Intro to Cybersecurity', 'Cisco', 'AQUIRED', 'https://www.credly.com/org/cisco'),
('CompTIA Security+ Prep', 'Coursera', 'PENDING', '');

-- LAB PLATFORMS
INSERT INTO lab_platforms (name, profile_url, progress, icon_class) VALUES
('TryHackMe', 'https://tryhackme.com/p/GGdulmina', 'Top 5% · Rank: Pro Hacker', 'devicon-kalilinux-original colored'),
('HackTheBox', 'https://app.hackthebox.com/profile/GGdulmina', 'Rank: Pro Hacker', 'devicon-kalilinux-original colored'),
('OverTheWire', 'https://overthewire.org/wargames/', 'Bandit Level 25 completed', 'devicon-bash-plain'),
('PortSwigger Labs', 'https://portswigger.net/web-security', 'Apprentice level completed', 'devicon-chrome-html5');
