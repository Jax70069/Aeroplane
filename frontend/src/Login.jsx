import { useState } from 'react';
import { Navigate, useNavigate } from 'react-router-dom';

function EyeIcon({ open }) {
  return (
    <svg width="18" height="18" viewBox="0 0 24 24" fill="none" aria-hidden="true">
      <path
        d="M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7S2 12 2 12Z"
        stroke="currentColor"
        strokeWidth="2"
        strokeLinejoin="round"
      />
      {open ? (
        <circle cx="12" cy="12" r="3" stroke="currentColor" strokeWidth="2" />
      ) : (
        <path d="M4 4l16 16" stroke="currentColor" strokeWidth="2" strokeLinecap="round" />
      )}
    </svg>
  );
}

export default function Login({ userEmail, onLogin }) {
  const navigate = useNavigate();
  const [username, setUsername] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [showPassword, setShowPassword] = useState(false);
  const [error, setError] = useState(null);

  // Demo-only auth state stored in localStorage (no backend yet).
  if (userEmail) return <Navigate to="/catalog" replace />;

  async function submit(e) {
    e.preventDefault();
    setError(null);

    const u = username.trim();
    const trimmedEmail = email.trim();
    const pw = password;

    if (!u) {
      setError('Username is required.');
      return;
    }
    if (!trimmedEmail) {
      setError('Email is required.');
      return;
    }
    if (!pw || pw.length < 4) {
      setError('Password must be at least 4 characters (demo validation).');
      return;
    }

    // Demo: treat this as successful login/signup by storing email.
    onLogin(trimmedEmail);
    navigate('/catalog');
  }

  return (
    <div className="auth-page">
      <div className="auth-left">
        <div className="auth-left-card">
          <h2 className="auth-title">Let's Catch Big Dreams!</h2>
          <p className="auth-subtitle">Pursue your dreams passionately and strive to achieve your goals every day.</p>

          {error && <p className="error auth-error">{error}</p>}

          <form className="auth-form" onSubmit={submit}>
            <label className="auth-field">
              <span className="auth-label">Username</span>
              <input
                className="auth-input"
                value={username}
                onChange={(e) => setUsername(e.target.value)}
                placeholder="Input Username"
                autoComplete="username"
                required
              />
            </label>

            <label className="auth-field">
              <span className="auth-label">Email</span>
              <input
                className="auth-input"
                type="email"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                placeholder="Input your email"
                autoComplete="email"
                required
              />
            </label>

            <label className="auth-field">
              <span className="auth-label">Password</span>
              <div className="auth-input-wrap">
                <input
                  className="auth-input auth-input-password"
                  type={showPassword ? 'text' : 'password'}
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  placeholder="Input your password"
                  autoComplete="current-password"
                  required
                />
                <button
                  type="button"
                  className="auth-eye"
                  onClick={() => setShowPassword((v) => !v)}
                  aria-label={showPassword ? 'Hide password' : 'Show password'}
                >
                  <EyeIcon open={showPassword} />
                </button>
              </div>
            </label>

            <button type="submit" className="auth-signup-btn">
              Sign Up
            </button>

            <p className="auth-terms">
              By continuing with Google, Apple, or Email, you agree to Matching Terms of Service and Privacy Policy.
            </p>

            <div className="auth-social-row">
              <button type="button" className="auth-social-btn auth-google" aria-label="Sign up with Google">
                <span className="auth-social-dot google-dot" /> Google
              </button>
              <button type="button" className="auth-social-btn auth-apple" aria-label="Sign up with Apple">
                <span className="auth-social-dot apple-dot" /> Apple
              </button>
            </div>

            <p className="auth-switch">
              Do have an account? <span className="auth-link">Sign In</span>
            </p>
          </form>
        </div>
      </div>

      <div className="auth-right" aria-hidden="true">
        <div className="auth-right-inner">
          <h3 className="auth-right-title">Catch Your Biggest Opportunities</h3>
          <p className="auth-right-text">
            Become part of our vibrant community of dedicated anglers. Dive into the world of fishing and embark on your
            exciting journey today.
          </p>
          <div className="auth-avatars">
            <div className="auth-avatar" />
            <div className="auth-avatar" />
            <div className="auth-avatar" />
            <div className="auth-avatar" />
          </div>
        </div>
      </div>
    </div>
  );
}

