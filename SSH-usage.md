## Using your SSH key with GitHub and other remotes

This short guide explains which SSH key to use, how to reuse the key you already added to GitHub, and simple commands to push/pull with SSH. Keep this file in your repo so you (or your supervisor) can quickly reference the steps later.

### Which file to copy (very important)
- Always copy the public key file: `~/.ssh/id_ed25519.pub` (or `~/.ssh/id_rsa.pub` if you used RSA).
- Never share the private key file: `~/.ssh/id_ed25519` (the file without `.pub`). If the private key is exposed, revoke it from GitHub and generate a new pair.

### Quick commands (generate, add to agent, copy)
Generate a new ed25519 key (if you don't already have one):
```bash
ssh-keygen -t ed25519 -C "your_email@example.com" -f ~/.ssh/id_ed25519
```
Add the private key to the SSH agent (so git/ssh can use it):
```bash
eval "$(ssh-agent -s)"
ssh-add ~/.ssh/id_ed25519
```
Copy the public key to clipboard (choose one that matches your environment):
```bash
# WSL: use Windows clipboard
cat ~/.ssh/id_ed25519.pub | clip.exe

# Linux X11
sudo apt update && sudo apt install xclip -y
xclip -sel clip < ~/.ssh/id_ed25519.pub

# Linux Wayland
sudo apt update && sudo apt install wl-clipboard -y
wl-copy < ~/.ssh/id_ed25519.pub

# fallback: print and copy manually
cat ~/.ssh/id_ed25519.pub
```

### Add the key to GitHub
1. Open https://github.com/settings/keys (or use the web UI).
2. Click **New SSH key**, give it a descriptive Title (e.g. `WSL - laptop - Oct 2025`), paste the single-line public key into the Key box, and save.

### Test the SSH connection to GitHub
```bash
ssh -T git@github.com
```
- On first connect accept the host fingerprint by typing `yes`.
- A successful message looks like: `Hi <username>! You've successfully authenticated, but GitHub does not provide shell access.`

### Use SSH for an existing repo (switch remote to SSH)
Inside your project folder (e.g. `/mnt/d/OOPs`):
```bash
git remote -v
git remote set-url origin git@github.com:YOUR_GITHUB_USERNAME/REPO_NAME.git
git remote -v  # confirm the SSH URL now
```
Then push/pull as usual:
```bash
git push -u origin main
git pull origin main
```

### Multiple GitHub accounts or keys (optional)
If you use several keys (work and personal), create or edit `~/.ssh/config` to tell ssh which key to use for which host alias:
```text
# personal account
Host github-personal
  HostName github.com
  User git
  IdentityFile ~/.ssh/id_ed25519_personal

# work account
Host github-work
  HostName github.com
  User git
  IdentityFile ~/.ssh/id_ed25519_work
```
Then set a repo remote using the host alias:
```bash
git remote set-url origin git@github-work:workuser/work-repo.git
```
This keeps keys separate and avoids permission errors.

### Local network remotes or self-hosted Git servers
- For another machine on your LAN, generate a key and add the public key to the server's `~/.ssh/authorized_keys` for the git user.
- Use an SSH remote like `git@192.168.1.10:/path/to/repo.git` or configure an alias in `~/.ssh/config`.

### Useful troubleshooting tips
- If `ssh -T git@github.com` says `Permission denied (publickey)`, check:
  - `ssh-add -l` to list keys loaded in ssh-agent
  - `cat ~/.ssh/id_ed25519.pub` to confirm the public key you added to GitHub matches
  - `ssh -vT git@github.com` for verbose debug output
- If a push fails with permission problems, confirm `git remote -v` uses the SSH URL and that the correct key is loaded.

### Revoke a key (if compromised or no longer used)
Go to https://github.com/settings/keys, find the key by its Title, and click **Delete**.
If you suspect the private key is leaked, delete it from GitHub and generate a new key pair right away.

### Quick checklist for future use
1. Ensure `~/.ssh/id_ed25519` and `~/.ssh/id_ed25519.pub` exist.
2. `ssh-add ~/.ssh/id_ed25519` (or add it to your OS keychain).
3. Confirm Git remote is `git@github.com:...` (not HTTPS) with `git remote -v`.
4. `git push` and `git pull` work without password prompts.

---
File created to help you and others reuse the SSH setup for pushing/pulling. If you want I can also add an example `~/.ssh/config` tailored to your machine and repo names.
