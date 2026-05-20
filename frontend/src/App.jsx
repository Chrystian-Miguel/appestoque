import React, { useState } from 'react';
import ProductionDashboard from './components/ProductionDashboard';
import ProductForm from './components/ProductForm';
import ProductList from './components/ProductList';
import RawMaterialList from './components/RawMaterialList';
import './App.css';

function App() {
  const [activeTab, setActiveTab] = useState('dashboard');
  const [editingProduct, setEditingProduct] = useState(null);

  const navButtonStyle = (tabName) => ({
    marginRight: '10px',
    padding: '10px 15px',
    cursor: 'pointer',
    background: activeTab === tabName ? '#007bff' : '#fff',
    color: activeTab === tabName ? '#fff' : '#333',
    border: '1px solid #ccc',
    borderRadius: '4px',
    fontWeight: activeTab === tabName ? 'bold' : 'normal',
  });

  return (
    <div className="App" style={{ minHeight: '100vh', background: '#f0f2f5', paddingBottom: '40px' }}>
      <header style={{ background: '#343a40', color: 'white', padding: '15px 20px', textAlign: 'center' }}>
        <h1 style={{ margin: 0 }}>Gestão de Produção e Estoque</h1>
      </header>

      <nav style={{ padding: '20px', display: 'flex', justifyContent: 'center', gap: '10px', background: '#e9ecef', borderBottom: '1px solid #ddd', marginBottom: '30px' }}>
        <button style={navButtonStyle('dashboard')} onClick={() => setActiveTab('dashboard')}>
          Dashboard
        </button>
        <button style={navButtonStyle('materials')} onClick={() => setActiveTab('materials')}>
          Matérias-Primas
        </button>
        <button style={navButtonStyle('products')} onClick={() => setActiveTab('products')}>
          Lista de Produtos
        </button>
        <button style={navButtonStyle('form')} onClick={() => { setActiveTab('form'); setEditingProduct(null); }}>
          Cadastrar Produto
        </button>
      </nav>

      <main style={{ padding: '0 20px' }}>
        {activeTab === 'dashboard' && <ProductionDashboard />}
        {activeTab === 'materials' && <RawMaterialList />}
        {activeTab === 'products' && (
          <ProductList onEdit={(product) => { setEditingProduct(product); setActiveTab('form'); }} />
        )}
        {activeTab === 'form' && (
          <ProductForm 
            onProductSaved={() => { setActiveTab('products'); setEditingProduct(null); }} 
            editingProduct={editingProduct}
            onCancelEdit={() => { setActiveTab('products'); setEditingProduct(null); }}
          />
        )}
      </main>
    </div>
  );
}

export default App;