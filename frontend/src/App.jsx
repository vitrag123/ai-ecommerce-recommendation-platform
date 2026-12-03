import { useEffect, useMemo, useState } from 'react'

const API = 'http://localhost:8080/api'
const USER_ID = 'demo-user'

function ProductCard({ product, recommended = false, onInteract }) {
  const id = product.id ?? product.productId
  return (
    <article className="product-card">
      <div className="image-wrap">
        <img src={product.imageUrl || 'https://placehold.co/600x400?text=Product'} alt={product.name} />
        {recommended && <span className="recommend-tag">For you</span>}
      </div>
      <div className="product-info">
        <span className="category">{product.category}</span>
        <h3>{product.name}</h3>
        <p>{product.description}</p>
        <div className="card-bottom">
          <strong>₹{Number(product.price).toLocaleString('en-IN')}</strong>
          <button onClick={() => onInteract(id, 'CLICK')}>View details</button>
        </div>
        {recommended && <small className="reason">{product.reason} · Match score {product.score}</small>}
      </div>
    </article>
  )
}

export default function App() {
  const [products, setProducts] = useState([])
  const [recommendations, setRecommendations] = useState([])
  const [search, setSearch] = useState('')
  const [message, setMessage] = useState('Loading products…')
  const [activeTab, setActiveTab] = useState('recommended')

  async function loadProducts(term = '') {
    try {
      const response = await fetch(`${API}/products${term ? `?search=${encodeURIComponent(term)}` : ''}`)
      if (!response.ok) throw new Error('Could not load products')
      setProducts(await response.json())
      setMessage('')
    } catch {
      setMessage('Cannot connect to the backend. Start Spring Boot on port 8080.')
    }
  }

  async function loadRecommendations() {
    try {
      const response = await fetch(`${API}/recommendations/${USER_ID}`)
      if (response.ok) setRecommendations(await response.json())
    } catch {
      // The catalog message already explains when the backend is unavailable.
    }
  }

  async function interact(productId, type) {
    try {
      await fetch(`${API}/interactions`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ userId: USER_ID, productId, type })
      })
      await loadRecommendations()
      setMessage(type === 'PURCHASE' ? 'Demo purchase interaction recorded.' : 'Your interest was recorded. Recommendations updated.')
    } catch {
      setMessage('Could not record interaction. Check the backend connection.')
    }
  }

  useEffect(() => {
    loadProducts()
    loadRecommendations()
  }, [])

  const visibleProducts = useMemo(() => products, [products])

  return (
    <div className="app-shell">
      <header className="topbar">
        <a className="brand" href="#"><span className="brand-mark">S</span> ShopSmart</a>
        <div className="user-chip"><span className="status-dot" /> Demo shopper</div>
      </header>

      <main>
        <section className="hero">
          <div>
            <span className="eyebrow">PERSONALIZED COMMERCE</span>
            <h1>Find something<br /><em>you’ll love.</em></h1>
            <p>Explore a curated collection shaped by your interests.</p>
            <label className="search-box">
              <span>⌕</span>
              <input value={search} onChange={e => setSearch(e.target.value)}
                onKeyDown={e => e.key === 'Enter' && loadProducts(search)}
                placeholder="Search products or categories…" />
              <button onClick={() => loadProducts(search)}>Search</button>
            </label>
          </div>
          <div className="hero-art">
            <div className="orb orb-one" /><div className="orb orb-two" />
            <div className="hero-card"><span>YOUR STYLE,</span><strong>YOUR<br />CHOICE.</strong><small>Recommendations that make sense.</small></div>
          </div>
        </section>

        {message && <div className="notice">{message}</div>}

        <section className="section">
          <div className="section-heading">
            <div><span className="eyebrow">CURATED FOR YOU</span><h2>Discover your next favorite</h2></div>
            <div className="tabs">
              <button className={activeTab === 'recommended' ? 'active' : ''} onClick={() => setActiveTab('recommended')}>Recommended</button>
              <button className={activeTab === 'all' ? 'active' : ''} onClick={() => setActiveTab('all')}>All products</button>
            </div>
          </div>

          {activeTab === 'recommended' ? (
            recommendations.length ? (
              <div className="product-grid">
                {recommendations.map(p => <ProductCard key={p.productId} product={p} recommended onInteract={interact} />)}
              </div>
            ) : (
              <div className="empty-state">
                <div className="sparkle">✳</div><h3>Your recommendations are warming up</h3>
                <p>Choose a product below and click “View details” to teach the demo engine what you like.</p>
                <button className="primary" onClick={() => setActiveTab('all')}>Explore products</button>
              </div>
            )
          ) : (
            <div className="product-grid">
              {visibleProducts.map(p => <ProductCard key={p.id} product={p} onInteract={interact} />)}
            </div>
          )}
        </section>

        <section className="how-it-works">
          <div><span className="eyebrow">BEHIND THE EXPERIENCE</span><h2>Recommendations<br />with a reason.</h2></div>
          <p>The demo engine learns from your views, clicks, and purchases. It compares product categories and tags with your interaction history, then ranks products you have not interacted with yet.</p>
          <div className="steps"><span>01 · INTERACT</span><span>02 · LEARN PREFERENCES</span><span>03 · PERSONALIZE</span></div>
        </section>
      </main>
      <footer>ShopSmart · AI-Powered E-Commerce Demo · Built with React & Spring Boot</footer>
    </div>
  )
}
