import React, { useState, useEffect } from 'react';
import { productService } from '../services/productService';
import { rawMaterialService } from '../services/rawMaterialService';
import { Plus, Trash2, Save, X } from 'lucide-react';

const ProductForm = ({ onProductSaved, editingProduct, onCancelEdit }) => {
    const [name, setName] = useState('');
    const [price, setPrice] = useState('');
    const [availableMaterials, setAvailableMaterials] = useState([]);
    const [selectedMaterials, setSelectedMaterials] = useState([{ rawMaterialName: '', quantityRequired: '' }]);
    const [loading, setLoading] = useState(false);

    useEffect(() => {
        const fetchMaterials = async () => {
            try {
                const data = await rawMaterialService.getAll();
                setAvailableMaterials(data);
            } catch (error) {
                console.error("Erro ao carregar matérias-primas", error);
            }
        };
        fetchMaterials();
    }, []);

    useEffect(() => {
        if (editingProduct) {
            setName(editingProduct.name);
            setPrice(editingProduct.price);
            if (editingProduct.materialsRequired && editingProduct.materialsRequired.length > 0) {
                setSelectedMaterials(editingProduct.materialsRequired.map(rm => ({
                    rawMaterialName: rm.rawMaterialName,
                    quantityRequired: rm.quantityRequired
                })));
            } else {
                setSelectedMaterials([{ rawMaterialName: '', quantityRequired: '' }]);
            }
        } else {
            setName('');
            setPrice('');
            setSelectedMaterials([{ rawMaterialName: '', quantityRequired: '' }]);
        }
    }, [editingProduct]);

    const handleMaterialChange = (index, field, value) => {
        const list = [...selectedMaterials];
        list[index][field] = value;
        setSelectedMaterials(list);
    };

    const addMaterialRow = () => {
        setSelectedMaterials([...selectedMaterials, { rawMaterialName: '', quantityRequired: '' }]);
    };

    const removeMaterialRow = (index) => {
        const list = [...selectedMaterials];
        list.splice(index, 1);
        setSelectedMaterials(list);
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        
        if (!name || !price) {
            alert("Nome e preço são obrigatórios.");
            return;
        }

        // Filter out empty rows
        const validMaterials = selectedMaterials
            .filter(item => item.rawMaterialName && item.quantityRequired)
            .map(item => ({
                rawMaterialName: item.rawMaterialName,
                quantityRequired: Number(item.quantityRequired)
            }));

        const productDTO = {
            name,
            price: Number(price),
            materialsRequired: validMaterials
        };

        setLoading(true);
        try {
            if (editingProduct) {
                await productService.updateProduct(editingProduct.id, productDTO);
                alert("Produto atualizado com sucesso!");
            } else {
                await productService.saveProduct(productDTO);
                alert("Produto cadastrado com sucesso!");
            }
            
            // Reset form
            setName('');
            setPrice('');
            setSelectedMaterials([{ rawMaterialName: '', quantityRequired: '' }]);
            if (onProductSaved) onProductSaved();
        } catch (error) {
            console.error("Erro ao salvar:", error);
            alert("Falha ao salvar o produto.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <div style={{ padding: '20px', maxWidth: '700px', background: '#fff', borderRadius: '8px', boxShadow: '0 2px 4px rgba(0,0,0,0.1)' }}>
            <h2>{editingProduct ? 'Editar Produto' : 'Cadastrar Novo Produto'}</h2>

            <form onSubmit={handleSubmit}>
                <div style={{ marginBottom: '15px' }}>
                    <label style={{ display: 'block', marginBottom: '5px', fontWeight: 'bold' }}>Nome do Produto</label>
                    <input
                        type="text"
                        value={name}
                        onChange={(e) => setName(e.target.value)}
                        style={{ width: '100%', padding: '10px', borderRadius: '4px', border: '1px solid #ccc' }}
                        placeholder="Ex: Mesa de Madeira"
                    />
                </div>

                <div style={{ marginBottom: '20px' }}>
                    <label style={{ display: 'block', marginBottom: '5px', fontWeight: 'bold' }}>Preço de Venda (R$)</label>
                    <input
                        type="number"
                        step="0.01"
                        value={price}
                        onChange={(e) => setPrice(e.target.value)}
                        style={{ width: '100%', padding: '10px', borderRadius: '4px', border: '1px solid #ccc' }}
                        placeholder="0.00"
                    />
                </div>

                <h4>Composição do Produto (Receita)</h4>
                
                {selectedMaterials.map((item, index) => (
                    <div key={index} style={{ display: 'flex', gap: '10px', marginBottom: '10px', alignItems: 'center' }}>
                        <select
                            value={item.rawMaterialName}
                            onChange={(e) => handleMaterialChange(index, 'rawMaterialName', e.target.value)}
                            style={{ flex: 2, padding: '10px', borderRadius: '4px', border: '1px solid #ccc' }}
                        >
                            <option value="">Selecione o material...</option>
                            {availableMaterials.map(mat => (
                                <option key={mat.id} value={mat.name}>
                                    {mat.name} (Estoque: {mat.stockQuantity})
                                </option>
                            ))}
                        </select>

                        <input
                            type="number"
                            placeholder="Qtd"
                            value={item.quantityRequired}
                            onChange={(e) => handleMaterialChange(index, 'quantityRequired', e.target.value)}
                            style={{ flex: 1, padding: '10px', borderRadius: '4px', border: '1px solid #ccc' }}
                            min="1"
                        />

                        {selectedMaterials.length > 1 && (
                            <button 
                                type="button" 
                                onClick={() => removeMaterialRow(index)}
                                style={{ background: 'transparent', border: 'none', color: '#dc3545', cursor: 'pointer', padding: '10px' }}
                            >
                                <Trash2 size={20} />
                            </button>
                        )}
                    </div>
                ))}

                <button 
                    type="button" 
                    onClick={addMaterialRow} 
                    style={{ background: 'transparent', color: '#007bff', border: 'none', cursor: 'pointer', display: 'flex', alignItems: 'center', gap: '5px', marginBottom: '20px' }}
                >
                    <Plus size={18} /> Adicionar Ingrediente
                </button>

                <div style={{ borderTop: '1px solid #eee', paddingTop: '20px', textAlign: 'right' }}>
                    {editingProduct && (
                        <button
                            type="button"
                            onClick={onCancelEdit}
                            style={{ background: '#6c757d', color: 'white', border: 'none', padding: '10px 20px', borderRadius: '4px', fontSize: '16px', cursor: 'pointer', marginRight: '10px' }}
                        >
                            <X size={18} style={{ verticalAlign: 'middle', marginRight: '5px' }} /> Cancelar
                        </button>
                    )}
                    <button 
                        type="submit" 
                        disabled={loading}
                        style={{ background: '#28a745', color: 'white', border: 'none', padding: '10px 20px', borderRadius: '4px', fontSize: '16px', cursor: 'pointer', display: 'inline-flex', alignItems: 'center', gap: '8px' }}
                    >
                        <Save size={18} /> {loading ? 'Salvando...' : (editingProduct ? 'Atualizar Produto' : 'Salvar Produto')}
                    </button>
                </div>
            </form>
        </div>
    );
};

export default ProductForm;