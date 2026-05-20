import React, { useState, useEffect } from 'react';
import { rawMaterialService } from '../services/rawMaterialService';
import { Trash2, Edit2, Plus, Save, X } from 'lucide-react';

const RawMaterialList = () => {
  const [materials, setMaterials] = useState([]);
  const [loading, setLoading] = useState(true);
  const [editingId, setEditingId] = useState(null);
  
  // Form State
  const [name, setName] = useState('');
  const [stockQuantity, setStockQuantity] = useState('');

  const fetchMaterials = async () => {
    setLoading(true);
    try {
      const data = await rawMaterialService.getAll();
      setMaterials(data);
    } catch (error) {
      console.error("Erro ao carregar matérias-primas", error);
      alert("Falha ao carregar as matérias-primas.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchMaterials();
  }, []);

  const handleEdit = (material) => {
    setEditingId(material.id);
    setName(material.name);
    setStockQuantity(material.stockQuantity);
  };

  const cancelEdit = () => {
    setEditingId(null);
    setName('');
    setStockQuantity('');
  };

  const handleSave = async (e) => {
    e.preventDefault();
    if (!name || stockQuantity === '') {
        alert("Preencha todos os campos.");
        return;
    }

    const payload = { 
        name, 
        stockQuantity: Number(stockQuantity) 
    };

    try {
      if (editingId) {
        await rawMaterialService.update(editingId, payload);
      } else {
        await rawMaterialService.create(payload);
      }
      cancelEdit();
      fetchMaterials();
    } catch (error) {
      console.error("Erro ao salvar:", error);
      alert("Erro ao salvar a matéria-prima.");
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm("Tem certeza que deseja excluir esta matéria-prima?")) {
      try {
        await rawMaterialService.delete(id);
        fetchMaterials();
      } catch (error) {
        console.error("Erro ao deletar:", error);
        alert("Erro ao excluir. Pode estar associada a um produto.");
      }
    }
  };

  return (
    <div style={{ padding: '20px', maxWidth: '800px', margin: '0 auto' }}>
      <h2>Gerenciamento de Matérias-Primas</h2>

      {/* Form Section */}
      <div style={{ background: '#f9f9f9', padding: '15px', borderRadius: '8px', marginBottom: '20px' }}>
        <h3>{editingId ? 'Editar Matéria-Prima' : 'Nova Matéria-Prima'}</h3>
        <form onSubmit={handleSave} style={{ display: 'flex', gap: '10px', alignItems: 'flex-end' }}>
          <div style={{ flex: 2 }}>
            <label style={{ display: 'block', marginBottom: '5px' }}>Nome</label>
            <input 
              type="text" 
              value={name} 
              onChange={(e) => setName(e.target.value)} 
              style={{ width: '100%', padding: '8px' }}
              placeholder="Ex: Madeira"
            />
          </div>
          <div style={{ flex: 1 }}>
            <label style={{ display: 'block', marginBottom: '5px' }}>Qtd Estoque</label>
            <input 
              type="number" 
              value={stockQuantity} 
              onChange={(e) => setStockQuantity(e.target.value)} 
              style={{ width: '100%', padding: '8px' }}
              placeholder="0"
              min="0"
            />
          </div>
          <div style={{ display: 'flex', gap: '5px' }}>
            <button type="submit" style={{ padding: '8px 15px', display: 'flex', alignItems: 'center', gap: '5px' }}>
              <Save size={18} /> Salvar
            </button>
            {editingId && (
              <button type="button" onClick={cancelEdit} style={{ padding: '8px 15px', background: '#ccc', color: '#333' }}>
                <X size={18} />
              </button>
            )}
          </div>
        </form>
      </div>

      {/* List Section */}
      {loading ? (
        <p>Carregando...</p>
      ) : materials.length === 0 ? (
        <p>Nenhuma matéria-prima cadastrada.</p>
      ) : (
        <table style={{ width: '100%', borderCollapse: 'collapse', marginTop: '20px' }}>
          <thead>
            <tr style={{ background: '#eee', textAlign: 'left' }}>
              <th style={{ padding: '10px', borderBottom: '2px solid #ddd' }}>Nome</th>
              <th style={{ padding: '10px', borderBottom: '2px solid #ddd' }}>Estoque</th>
              <th style={{ padding: '10px', borderBottom: '2px solid #ddd', width: '100px' }}>Ações</th>
            </tr>
          </thead>
          <tbody>
            {materials.map((mat) => (
              <tr key={mat.id} style={{ borderBottom: '1px solid #ddd' }}>
                <td style={{ padding: '10px' }}>{mat.name}</td>
                <td style={{ padding: '10px' }}>{mat.stockQuantity}</td>
                <td style={{ padding: '10px', display: 'flex', gap: '10px' }}>
                  <button onClick={() => handleEdit(mat)} style={{ background: 'transparent', color: '#0056b3', border: 'none', cursor: 'pointer', padding: '5px' }}>
                    <Edit2 size={18} />
                  </button>
                  <button onClick={() => handleDelete(mat.id)} style={{ background: 'transparent', color: '#dc3545', border: 'none', cursor: 'pointer', padding: '5px' }}>
                    <Trash2 size={18} />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default RawMaterialList;