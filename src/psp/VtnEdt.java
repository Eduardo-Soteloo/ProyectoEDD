/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package psp;

import cjb.ci.CtrlInterfaz;
import cjb.ci.Mensajes;
import java.awt.Color;
import cjb.ci.Validaciones;
import clase.ManipulaArchivos;
import edd.NodoML;

/**
 *
 * @author sebas
 */
public class VtnEdt extends javax.swing.JFrame
{

    /**
     * Creates new form VtnElim
     */
    public VtnEdt()
    {
        initComponents();

        cargarDependencias(comboEditarDependencia);
        cargarDependencias(comboDependenciaHospitalEdt);
        cargarDependencias(comboDependenciaEditarE);
        cargarDependencias(comboDepPacienteEditar);

        comboEditarDependencia.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object item = comboEditarDependencia.getSelectedItem();
                if (item instanceof Dependencia)
                {
                    Dependencia dep = (Dependencia) item;
                    txtEditarNombreDep1.setText(dep.getNombre());
                    txtEditarTipoDep.setText(String.valueOf(dep.getTipo()));
                } else
                {
                    txtEditarNombreDep1.setText("");
                    txtEditarTipoDep.setText("");
                }
            }
        });

        comboDependenciaHospitalEdt.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object item = comboDependenciaHospitalEdt.getSelectedItem();
                if (item instanceof Dependencia)
                {
                    cargarHospitales(comboHospitalEditar, (Dependencia) item);
                } else
                {
                    comboHospitalEditar.removeAllItems();
                    comboHospitalEditar.addItem("Seleccione uno...");
                }
            }
        });

        comboHospitalEditar.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object item = comboHospitalEditar.getSelectedItem();
                if (item instanceof Hospital)
                {
                    Hospital hosp = (Hospital) item;
                    txtEditarNombreHosp.setText(hosp.getNombre());
                    txtEditarDireccionHosp.setText(hosp.getDir());
                } else
                {
                    txtEditarNombreHosp.setText("");
                    txtEditarDireccionHosp.setText("");
                }
            }
        });

        comboDependenciaEditarE.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object item = comboDependenciaEditarE.getSelectedItem();
                if (item instanceof Dependencia)
                {
                    cargarHospitales(comboHospitalEditarE, (Dependencia) item);
                } else
                {
                    comboHospitalEditarE.removeAllItems();
                    comboHospitalEditarE.addItem("Seleccione uno...");
                    comboEspecialidadEdt.removeAllItems();
                    comboEspecialidadEdt.addItem("Seleccione una...");
                }
            }
        });

        comboHospitalEditarE.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object itemDep = comboDependenciaEditarE.getSelectedItem();
                Object itemHosp = comboHospitalEditarE.getSelectedItem();
                if (itemDep instanceof Dependencia && itemHosp instanceof Hospital)
                {
                    cargarEspecialidades(comboEspecialidadEdt, (Dependencia) itemDep, (Hospital) itemHosp);
                } else
                {
                    comboEspecialidadEdt.removeAllItems();
                    comboEspecialidadEdt.addItem("Seleccione una...");
                }
            }
        });

        comboEspecialidadEdt.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object item = comboEspecialidadEdt.getSelectedItem();
                if (item instanceof Especialidad)
                {
                    Especialidad esp = (Especialidad) item;
                    txtNomEspecialidadEdt.setText(esp.getNombre());
                    txtNumCamasEdt.setText(String.valueOf(esp.getnCamas()));
                    txtNumMedicosEdt.setText(String.valueOf(esp.getnMedicos()));
                } else
                {
                    txtNomEspecialidadEdt.setText("");
                    txtNumCamasEdt.setText("");
                    txtNumMedicosEdt.setText("");
                }
            }
        });

        comboDepPacienteEditar.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object item = comboDepPacienteEditar.getSelectedItem();
                if (item instanceof Dependencia)
                {
                    cargarHospitales(comboHospPacienteEditar, (Dependencia) item);
                } else
                {
                    comboHospPacienteEditar.removeAllItems();
                    comboHospPacienteEditar.addItem("Seleccione uno...");
                    comboEspPacienteEditar.removeAllItems();
                    comboEspPacienteEditar.addItem("Seleccione uno...");
                    comboEspecialidadPacienteEditar.removeAllItems();
                    comboEspecialidadPacienteEditar.addItem("Seleccione uno...");
                }
            }
        });

        comboHospPacienteEditar.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object itemDep = comboDepPacienteEditar.getSelectedItem();
                Object itemHosp = comboHospPacienteEditar.getSelectedItem();
                if (itemDep instanceof Dependencia && itemHosp instanceof Hospital)
                {
                    cargarEspecialidades(comboEspPacienteEditar, (Dependencia) itemDep, (Hospital) itemHosp);
                } else
                {
                    comboEspPacienteEditar.removeAllItems();
                    comboEspPacienteEditar.addItem("Seleccione una...");
                    comboEspecialidadPacienteEditar.removeAllItems();
                    comboEspecialidadPacienteEditar.addItem("Seleccione uno...");
                }
            }
        });

        comboEspPacienteEditar.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object itemDep = comboDepPacienteEditar.getSelectedItem();
                Object itemHosp = comboHospPacienteEditar.getSelectedItem();
                Object itemEsp = comboEspPacienteEditar.getSelectedItem();
                if (itemDep instanceof Dependencia && itemHosp instanceof Hospital && itemEsp instanceof Especialidad)
                {
                    cargarPacientes(comboEspecialidadPacienteEditar, (Dependencia) itemDep, (Hospital) itemHosp, (Especialidad) itemEsp);
                } else
                {
                    comboEspecialidadPacienteEditar.removeAllItems();
                    comboEspecialidadPacienteEditar.addItem("Seleccione uno...");
                }
            }
        });

        comboEspecialidadPacienteEditar.addActionListener(new java.awt.event.ActionListener()
        {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                Object item = comboEspecialidadPacienteEditar.getSelectedItem();
                if (item instanceof Paciente)
                {
                    Paciente pac = (Paciente) item;
                    txtEdtNomPac.setText(pac.getNombre());
                    radioActivo.setSelected(pac.getStatus() == 'A');
                    radioInactivo.setSelected(pac.getStatus() != 'A');
                    jRadioHombre.setSelected(pac.getSexo() == 'M');
                    jRadioMujer.setSelected(pac.getSexo() != 'M');
                    try
                    {
                        java.util.Date fecha = new java.text.SimpleDateFormat("dd/MM/yyyy").parse(pac.getVigencia());
                        jDateChooser1.setDate(fecha);
                    } catch (Exception e)
                    {
                        jDateChooser1.setDate(null);
                    }
                } else
                {
                    txtEdtNomPac.setText("");
                    grupoEstatus.clearSelection();
                    grupoSexo.clearSelection();
                    jDateChooser1.setDate(null);
                }
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        grupoSexo = new javax.swing.ButtonGroup();
        grupoEstatus = new javax.swing.ButtonGroup();
        jPanel10 = new javax.swing.JPanel();
        jButton8 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel6 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        btn7 = new javax.swing.JPanel();
        comboEditarDependencia = new javax.swing.JComboBox<>();
        btnGuardarCambiosDep = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        txtEditarTipoDep = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtEditarNombreDep1 = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        comboHospitalEditar = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        btn8 = new javax.swing.JPanel();
        comboDependenciaHospitalEdt = new javax.swing.JComboBox<>();
        jLabel25 = new javax.swing.JLabel();
        txtEditarNombreHosp = new javax.swing.JTextField();
        txtEditarDireccionHosp = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        btnGuardarCambiosHosp = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        comboHospitalEditarE = new javax.swing.JComboBox<>();
        jLabel24 = new javax.swing.JLabel();
        comboEspecialidadEdt = new javax.swing.JComboBox<>();
        jLabel26 = new javax.swing.JLabel();
        comboDependenciaEditarE = new javax.swing.JComboBox<>();
        btn11 = new javax.swing.JPanel();
        btnGuardarCambiosEspecialidad = new javax.swing.JButton();
        jLabel28 = new javax.swing.JLabel();
        txtNomEspecialidadEdt = new javax.swing.JTextField();
        txtNumCamasEdt = new javax.swing.JTextField();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        txtNumMedicosEdt = new javax.swing.JTextField();
        jPanel9 = new javax.swing.JPanel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        comboEspecialidadPacienteEditar = new javax.swing.JComboBox<>();
        comboDepPacienteEditar = new javax.swing.JComboBox<>();
        comboHospPacienteEditar = new javax.swing.JComboBox<>();
        jLabel32 = new javax.swing.JLabel();
        btn10 = new javax.swing.JPanel();
        btnGuardarCambiosPaciente = new javax.swing.JButton();
        comboEspPacienteEditar = new javax.swing.JComboBox<>();
        jLabel38 = new javax.swing.JLabel();
        txtEdtNomPac = new javax.swing.JTextField();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jRadioHombre = new javax.swing.JRadioButton();
        jRadioMujer = new javax.swing.JRadioButton();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        radioActivo = new javax.swing.JRadioButton();
        radioInactivo = new javax.swing.JRadioButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btn1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        btn2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        btn3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        btn4 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        btn5 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton5 = new javax.swing.JButton();
        btn6 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();

        addWindowListener(new java.awt.event.WindowAdapter()
        {
            public void windowClosing(java.awt.event.WindowEvent evt)
            {
                formWindowClosing(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton8.setBackground(new java.awt.Color(204, 66, 88));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton8.setText("Imprimir");
        jButton8.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jButton8MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jButton8MouseExited(evt);
            }
        });
        jButton8.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel10.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, -20, 300, 70));

        getContentPane().add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 270, 30));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel5.setBackground(new java.awt.Color(204, 42, 68));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel14.setText("Editar");
        jPanel5.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel3.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 680, 120));

        jTabbedPane1.setBackground(new java.awt.Color(204, 42, 68));

        jPanel6.setBackground(new java.awt.Color(204, 42, 68));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setText("Nuevo Tipo:");
        jPanel6.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 110, 380, -1));

        btn7.setBackground(new java.awt.Color(204, 42, 68));
        btn7.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn7MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn7MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn7MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn7MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn7MouseReleased(evt);
            }
        });
        btn7.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn7KeyPressed(evt);
            }
        });
        btn7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel6.add(btn7, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 180, 140, 40));

        comboEditarDependencia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione un..." }));
        jPanel6.add(comboEditarDependencia, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 80, 200, -1));

        btnGuardarCambiosDep.setBackground(new java.awt.Color(204, 66, 88));
        btnGuardarCambiosDep.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardarCambiosDep.setText("Editar");
        btnGuardarCambiosDep.setBorderPainted(false);
        btnGuardarCambiosDep.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btnGuardarCambiosDepMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btnGuardarCambiosDepMouseExited(evt);
            }
        });
        btnGuardarCambiosDep.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnGuardarCambiosDepActionPerformed(evt);
            }
        });
        jPanel6.add(btnGuardarCambiosDep, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 220, 70, 20));
        jPanel6.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, -1, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel18.setText("Seleccione la dependencia a editar:");
        jPanel6.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 40, 380, -1));

        txtEditarTipoDep.setEnabled(false);
        txtEditarTipoDep.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                txtEditarTipoDepKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                txtEditarTipoDepKeyTyped(evt);
            }
        });
        jPanel6.add(txtEditarTipoDep, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 130, 190, 32));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setText("Nuevo Nombre:");
        jPanel6.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 380, -1));

        txtEditarNombreDep1.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                txtEditarNombreDep1ActionPerformed(evt);
            }
        });
        txtEditarNombreDep1.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                txtEditarNombreDep1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                txtEditarNombreDep1KeyTyped(evt);
            }
        });
        jPanel6.add(txtEditarNombreDep1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 190, 32));

        jTabbedPane1.addTab("Dependencia", jPanel6);

        jPanel7.setBackground(new java.awt.Color(204, 42, 68));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        comboHospitalEditar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione uno..." }));
        comboHospitalEditar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                comboHospitalEditarActionPerformed(evt);
            }
        });
        jPanel7.add(comboHospitalEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 60, 180, 30));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setText("Seleccione la Dependencia:");
        jPanel7.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, 210, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setText("Hospital a eliminar");
        jPanel7.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 40, 210, -1));

        btn8.setBackground(new java.awt.Color(204, 42, 68));
        btn8.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn8MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn8MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn8MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn8MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn8MouseReleased(evt);
            }
        });
        btn8.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn8KeyPressed(evt);
            }
        });
        btn8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel7.add(btn8, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 220, 140, 40));

        comboDependenciaHospitalEdt.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione una..." }));
        comboDependenciaHospitalEdt.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                comboDependenciaHospitalEdtActionPerformed(evt);
            }
        });
        jPanel7.add(comboDependenciaHospitalEdt, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 60, 180, 30));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel25.setText("Nuevo Nombre:");
        jPanel7.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 380, -1));

        txtEditarNombreHosp.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                txtEditarNombreHospKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                txtEditarNombreHospKeyTyped(evt);
            }
        });
        jPanel7.add(txtEditarNombreHosp, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 190, 32));

        txtEditarDireccionHosp.setEnabled(false);
        txtEditarDireccionHosp.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                txtEditarDireccionHospKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                txtEditarDireccionHospKeyTyped(evt);
            }
        });
        jPanel7.add(txtEditarDireccionHosp, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 130, 190, 32));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setText("Nueva Dirección:");
        jPanel7.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 110, 380, -1));

        btnGuardarCambiosHosp.setBackground(new java.awt.Color(204, 66, 88));
        btnGuardarCambiosHosp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardarCambiosHosp.setText("Editar");
        btnGuardarCambiosHosp.setBorderPainted(false);
        btnGuardarCambiosHosp.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btnGuardarCambiosHospMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btnGuardarCambiosHospMouseExited(evt);
            }
        });
        btnGuardarCambiosHosp.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnGuardarCambiosHospActionPerformed(evt);
            }
        });
        jPanel7.add(btnGuardarCambiosHosp, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 190, 70, 20));

        jTabbedPane1.addTab("Hospital", jPanel7);

        jPanel8.setBackground(new java.awt.Color(204, 42, 68));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel23.setText("Seleccione el Hospital:");
        jPanel8.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 20, 210, -1));

        comboHospitalEditarE.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione uno..." }));
        comboHospitalEditarE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                comboHospitalEditarEActionPerformed(evt);
            }
        });
        jPanel8.add(comboHospitalEditarE, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 40, 180, 30));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel24.setText("Seleccione la Especialidad:");
        jPanel8.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 80, 320, -1));

        comboEspecialidadEdt.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione una..." }));
        comboEspecialidadEdt.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                comboEspecialidadEdtActionPerformed(evt);
            }
        });
        jPanel8.add(comboEspecialidadEdt, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 100, 180, 30));

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel26.setText("Seleccione la Dependencia:");
        jPanel8.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 210, -1));

        comboDependenciaEditarE.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione una..." }));
        comboDependenciaEditarE.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                comboDependenciaEditarEActionPerformed(evt);
            }
        });
        jPanel8.add(comboDependenciaEditarE, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, 180, 30));

        btn11.setBackground(new java.awt.Color(204, 42, 68));
        btn11.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn11MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn11MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn11MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn11MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn11MouseReleased(evt);
            }
        });
        btn11.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn11KeyPressed(evt);
            }
        });
        btn11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnGuardarCambiosEspecialidad.setBackground(new java.awt.Color(204, 66, 88));
        btnGuardarCambiosEspecialidad.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardarCambiosEspecialidad.setText("Editar");
        btnGuardarCambiosEspecialidad.setBorderPainted(false);
        btnGuardarCambiosEspecialidad.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btnGuardarCambiosEspecialidadMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btnGuardarCambiosEspecialidadMouseExited(evt);
            }
        });
        btnGuardarCambiosEspecialidad.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnGuardarCambiosEspecialidadActionPerformed(evt);
            }
        });
        btn11.add(btnGuardarCambiosEspecialidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 70, 20));

        jPanel8.add(btn11, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 270, 140, 40));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel28.setText("Nombre de la especialidad:");
        jPanel8.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, 210, -1));

        txtNomEspecialidadEdt.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                txtNomEspecialidadEdtActionPerformed(evt);
            }
        });
        txtNomEspecialidadEdt.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                txtNomEspecialidadEdtKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                txtNomEspecialidadEdtKeyTyped(evt);
            }
        });
        jPanel8.add(txtNomEspecialidadEdt, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 160, 176, 32));

        txtNumCamasEdt.setEnabled(false);
        txtNumCamasEdt.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                txtNumCamasEdtKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                txtNumCamasEdtKeyTyped(evt);
            }
        });
        jPanel8.add(txtNumCamasEdt, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, 176, 32));

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel36.setText("Número de camas:");
        jPanel8.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 140, 210, -1));

        jLabel37.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel37.setText("Medicos:");
        jPanel8.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 200, 210, -1));

        txtNumMedicosEdt.setEnabled(false);
        txtNumMedicosEdt.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                txtNumMedicosEdtKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                txtNumMedicosEdtKeyTyped(evt);
            }
        });
        jPanel8.add(txtNumMedicosEdt, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 220, 176, 32));

        jTabbedPane1.addTab("Especialidad", jPanel8);

        jPanel9.setBackground(new java.awt.Color(204, 42, 68));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel29.setText("Seleccione la Dependencia:");
        jPanel9.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 210, -1));

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel30.setText("Seleccione el Hospital:");
        jPanel9.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 20, 210, -1));

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel31.setText("Nombre del Paciente:");
        jPanel9.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 80, 210, -1));

        comboEspecialidadPacienteEditar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione uno..." }));
        comboEspecialidadPacienteEditar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                comboEspecialidadPacienteEditarActionPerformed(evt);
            }
        });
        jPanel9.add(comboEspecialidadPacienteEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 110, 180, -1));

        comboDepPacienteEditar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione una..." }));
        comboDepPacienteEditar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                comboDepPacienteEditarActionPerformed(evt);
            }
        });
        jPanel9.add(comboDepPacienteEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 180, -1));

        comboHospPacienteEditar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione uno..." }));
        comboHospPacienteEditar.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                comboHospPacienteEditarActionPerformed(evt);
            }
        });
        jPanel9.add(comboHospPacienteEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 50, 180, -1));

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel32.setText("Seleccione la especialidad:");
        jPanel9.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 90, 210, -1));

        btn10.setBackground(new java.awt.Color(204, 42, 68));
        btn10.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn10MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn10MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn10MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn10MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn10MouseReleased(evt);
            }
        });
        btn10.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn10KeyPressed(evt);
            }
        });
        btn10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnGuardarCambiosPaciente.setBackground(new java.awt.Color(204, 66, 88));
        btnGuardarCambiosPaciente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardarCambiosPaciente.setText("Editar");
        btnGuardarCambiosPaciente.setBorderPainted(false);
        btnGuardarCambiosPaciente.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btnGuardarCambiosPacienteMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btnGuardarCambiosPacienteMouseExited(evt);
            }
        });
        btnGuardarCambiosPaciente.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                btnGuardarCambiosPacienteActionPerformed(evt);
            }
        });
        btn10.add(btnGuardarCambiosPaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 70, 20));

        jPanel9.add(btn10, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 280, 140, 40));

        comboEspPacienteEditar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione una..." }));
        jPanel9.add(comboEspPacienteEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 180, -1));

        jLabel38.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel38.setText("Nombre del Paciente:");
        jPanel9.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 210, -1));

        txtEdtNomPac.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                txtEdtNomPacActionPerformed(evt);
            }
        });
        txtEdtNomPac.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                txtEdtNomPacKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                txtEdtNomPacKeyTyped(evt);
            }
        });
        jPanel9.add(txtEdtNomPac, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 176, 32));

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel39.setText("Vigencia:");
        jPanel9.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, 210, -1));

        jLabel40.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel40.setText("Estatus:");
        jPanel9.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 140, 210, -1));

        jLabel41.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel41.setText("Sexo:");
        jPanel9.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 210, 210, 20));

        grupoSexo.add(jRadioHombre);
        jRadioHombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jRadioHombre.setText("Hombre");
        jRadioHombre.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jRadioHombreActionPerformed(evt);
            }
        });
        jPanel9.add(jRadioHombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 230, -1, 20));

        grupoSexo.add(jRadioMujer);
        jRadioMujer.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jRadioMujer.setText("Mujer");
        jPanel9.add(jRadioMujer, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 250, -1, 20));
        jPanel9.add(jDateChooser1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 230, 176, 32));

        grupoEstatus.add(radioActivo);
        radioActivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        radioActivo.setText("Activo");
        jPanel9.add(radioActivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(269, 160, 60, -1));

        grupoEstatus.add(radioInactivo);
        radioInactivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        radioInactivo.setText("Inactivo");
        jPanel9.add(radioInactivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(268, 180, 70, -1));

        jTabbedPane1.addTab("Paciente", jPanel9);

        jPanel3.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 180, 530, 370));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 0, 680, 600));

        jPanel1.setBackground(new java.awt.Color(204, 42, 68));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tw Cen MT", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Hospital");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, 200, 40));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 170, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 170, 3));

        jPanel2.setBackground(new java.awt.Color(204, 66, 88));
        jPanel2.setForeground(new java.awt.Color(204, 0, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btn1.setBackground(new java.awt.Color(204, 42, 68));
        btn1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn1MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn1MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn1MouseReleased(evt);
            }
        });
        btn1.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn1KeyPressed(evt);
            }
        });
        btn1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Eliminar");
        btn1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, 190, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/Wheelchair_1.png"))); // NOI18N
        btn1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jButton1.setBackground(new java.awt.Color(204, 66, 88));
        jButton1.setBorderPainted(false);
        jButton1.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jButton1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jButton1MouseExited(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton1ActionPerformed(evt);
            }
        });
        btn1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 300, 40));

        jPanel2.add(btn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 280, 20));

        btn2.setBackground(new java.awt.Color(204, 42, 68));
        btn2.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn2MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn2MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn2MouseReleased(evt);
            }
        });
        btn2.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn2KeyPressed(evt);
            }
        });
        btn2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Editar");
        btn2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, 190, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/Physical Therapy.png"))); // NOI18N
        btn2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jButton2.setBackground(new java.awt.Color(204, 66, 88));
        jButton2.setBorderPainted(false);
        jButton2.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jButton2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jButton2MouseExited(evt);
            }
        });
        jButton2.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton2ActionPerformed(evt);
            }
        });
        btn2.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 300, 40));

        jPanel2.add(btn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 280, 20));

        btn3.setBackground(new java.awt.Color(204, 42, 68));
        btn3.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn3MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn3MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn3MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn3MouseReleased(evt);
            }
        });
        btn3.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn3KeyPressed(evt);
            }
        });
        btn3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Remodelaciones");
        btn3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, 190, -1));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/Recurring Appointment Exception.png"))); // NOI18N
        btn3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jButton3.setBackground(new java.awt.Color(204, 66, 88));
        jButton3.setBorderPainted(false);
        jButton3.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jButton3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jButton3MouseExited(evt);
            }
        });
        jButton3.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton3ActionPerformed(evt);
            }
        });
        btn3.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 300, 40));

        jPanel2.add(btn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 20));

        btn4.setBackground(new java.awt.Color(204, 42, 68));
        btn4.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn4MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn4MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn4MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn4MouseReleased(evt);
            }
        });
        btn4.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn4KeyPressed(evt);
            }
        });
        btn4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setText("Cambiar nivel");
        btn4.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, 190, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/To Do List.png"))); // NOI18N
        btn4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jButton4.setBackground(new java.awt.Color(204, 66, 88));
        jButton4.setBorderPainted(false);
        jButton4.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jButton4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jButton4MouseExited(evt);
            }
        });
        jButton4.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton4ActionPerformed(evt);
            }
        });
        btn4.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 300, 40));

        jPanel2.add(btn4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 280, 20));

        btn5.setBackground(new java.awt.Color(204, 42, 68));
        btn5.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn5MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn5MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn5MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn5MouseReleased(evt);
            }
        });
        btn5.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn5KeyPressed(evt);
            }
        });
        btn5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setText("Alta de pacientes");
        btn5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, 190, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/Descending Sorting.png"))); // NOI18N
        btn5.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jButton5.setBackground(new java.awt.Color(204, 66, 88));
        jButton5.setBorderPainted(false);
        jButton5.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jButton5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jButton5MouseExited(evt);
            }
        });
        jButton5.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton5ActionPerformed(evt);
            }
        });
        btn5.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 300, 40));

        jPanel2.add(btn5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 280, 20));

        btn6.setBackground(new java.awt.Color(204, 42, 68));
        btn6.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                btn6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                btn6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                btn6MouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt)
            {
                btn6MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt)
            {
                btn6MouseReleased(evt);
            }
        });
        btn6.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyPressed(java.awt.event.KeyEvent evt)
            {
                btn6KeyPressed(evt);
            }
        });
        btn6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setText("Añadir");
        btn6.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, 190, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/Graph.png"))); // NOI18N
        btn6.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jButton6.setBackground(new java.awt.Color(204, 66, 88));
        jButton6.setBorderPainted(false);
        jButton6.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseEntered(java.awt.event.MouseEvent evt)
            {
                jButton6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt)
            {
                jButton6MouseExited(evt);
            }
        });
        jButton6.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                jButton6ActionPerformed(evt);
            }
        });
        btn6.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 300, 40));

        jPanel2.add(btn6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 280, 20));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 270, 120));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 600));

        setSize(new java.awt.Dimension(966, 608));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton1MouseEntered
    {//GEN-HEADEREND:event_jButton1MouseEntered
        jButton1.setBackground(Color.red);      // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseEntered

    private void jButton1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton1MouseExited
    {//GEN-HEADEREND:event_jButton1MouseExited
        jButton1.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1MouseExited

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton1ActionPerformed
    {//GEN-HEADEREND:event_jButton1ActionPerformed
        new VtnElim().setVisible(true);
        this.dispose();// TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btn1MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn1MouseClicked
    {//GEN-HEADEREND:event_btn1MouseClicked

    }//GEN-LAST:event_btn1MouseClicked

    private void btn1MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn1MouseEntered
    {//GEN-HEADEREND:event_btn1MouseEntered
        btn1.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn1MouseEntered

    private void btn1MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn1MouseExited
    {//GEN-HEADEREND:event_btn1MouseExited
        btn1.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
    }//GEN-LAST:event_btn1MouseExited

    private void btn1MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn1MousePressed
    {//GEN-HEADEREND:event_btn1MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn1MousePressed

    private void btn1MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn1MouseReleased
    {//GEN-HEADEREND:event_btn1MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn1MouseReleased

    private void btn1KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn1KeyPressed
    {//GEN-HEADEREND:event_btn1KeyPressed

        // TODO add your handling code here:
    }//GEN-LAST:event_btn1KeyPressed

    private void jButton2MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton2MouseEntered
    {//GEN-HEADEREND:event_jButton2MouseEntered
        jButton2.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2MouseEntered

    private void jButton2MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton2MouseExited
    {//GEN-HEADEREND:event_jButton2MouseExited
        jButton2.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
        // btn1.setBackground(new Color(204,66,88));        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2MouseExited

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton2ActionPerformed
    {//GEN-HEADEREND:event_jButton2ActionPerformed
        new VtnEdt().setVisible(true);
        this.dispose();        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void btn2MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn2MouseClicked
    {//GEN-HEADEREND:event_btn2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn2MouseClicked

    private void btn2MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn2MouseEntered
    {//GEN-HEADEREND:event_btn2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn2MouseEntered

    private void btn2MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn2MouseExited
    {//GEN-HEADEREND:event_btn2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn2MouseExited

    private void btn2MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn2MousePressed
    {//GEN-HEADEREND:event_btn2MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn2MousePressed

    private void btn2MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn2MouseReleased
    {//GEN-HEADEREND:event_btn2MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn2MouseReleased

    private void btn2KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn2KeyPressed
    {//GEN-HEADEREND:event_btn2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn2KeyPressed

    private void jButton3MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton3MouseEntered
    {//GEN-HEADEREND:event_jButton3MouseEntered
        jButton3.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3MouseEntered

    private void jButton3MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton3MouseExited
    {//GEN-HEADEREND:event_jButton3MouseExited
        jButton3.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3MouseExited

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton3ActionPerformed
    {//GEN-HEADEREND:event_jButton3ActionPerformed
        new VtnRem().setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void btn3MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn3MouseClicked
    {//GEN-HEADEREND:event_btn3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn3MouseClicked

    private void btn3MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn3MouseEntered
    {//GEN-HEADEREND:event_btn3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn3MouseEntered

    private void btn3MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn3MouseExited
    {//GEN-HEADEREND:event_btn3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn3MouseExited

    private void btn3MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn3MousePressed
    {//GEN-HEADEREND:event_btn3MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn3MousePressed

    private void btn3MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn3MouseReleased
    {//GEN-HEADEREND:event_btn3MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn3MouseReleased

    private void btn3KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn3KeyPressed
    {//GEN-HEADEREND:event_btn3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn3KeyPressed

    private void jButton4MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton4MouseEntered
    {//GEN-HEADEREND:event_jButton4MouseEntered
        jButton4.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4MouseEntered

    private void jButton4MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton4MouseExited
    {//GEN-HEADEREND:event_jButton4MouseExited
        jButton4.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4MouseExited

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton4ActionPerformed
    {//GEN-HEADEREND:event_jButton4ActionPerformed
        new VtnOrdPac().setVisible(true);
        this.dispose();// TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void btn4MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn4MouseClicked
    {//GEN-HEADEREND:event_btn4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4MouseClicked

    private void btn4MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn4MouseEntered
    {//GEN-HEADEREND:event_btn4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4MouseEntered

    private void btn4MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn4MouseExited
    {//GEN-HEADEREND:event_btn4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4MouseExited

    private void btn4MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn4MousePressed
    {//GEN-HEADEREND:event_btn4MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4MousePressed

    private void btn4MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn4MouseReleased
    {//GEN-HEADEREND:event_btn4MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4MouseReleased

    private void btn4KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn4KeyPressed
    {//GEN-HEADEREND:event_btn4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4KeyPressed

    private void jButton5MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton5MouseEntered
    {//GEN-HEADEREND:event_jButton5MouseEntered
        jButton5.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5MouseEntered

    private void jButton5MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton5MouseExited
    {//GEN-HEADEREND:event_jButton5MouseExited
        jButton5.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5MouseExited

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton5ActionPerformed
    {//GEN-HEADEREND:event_jButton5ActionPerformed
        new VtnAtPac().setVisible(true);
        this.dispose();        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void btn5MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn5MouseClicked
    {//GEN-HEADEREND:event_btn5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn5MouseClicked

    private void btn5MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn5MouseEntered
    {//GEN-HEADEREND:event_btn5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn5MouseEntered

    private void btn5MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn5MouseExited
    {//GEN-HEADEREND:event_btn5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn5MouseExited

    private void btn5MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn5MousePressed
    {//GEN-HEADEREND:event_btn5MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn5MousePressed

    private void btn5MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn5MouseReleased
    {//GEN-HEADEREND:event_btn5MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn5MouseReleased

    private void btn5KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn5KeyPressed
    {//GEN-HEADEREND:event_btn5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn5KeyPressed

    private void jButton6MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton6MouseEntered
    {//GEN-HEADEREND:event_jButton6MouseEntered
        jButton6.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6MouseEntered

    private void jButton6MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton6MouseExited
    {//GEN-HEADEREND:event_jButton6MouseExited
        jButton6.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6MouseExited

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton6ActionPerformed
    {//GEN-HEADEREND:event_jButton6ActionPerformed
        new VtnAñadir().setVisible(true);
        this.dispose();        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void btn6MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn6MouseClicked
    {//GEN-HEADEREND:event_btn6MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn6MouseClicked

    private void btn6MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn6MouseEntered
    {//GEN-HEADEREND:event_btn6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn6MouseEntered

    private void btn6MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn6MouseExited
    {//GEN-HEADEREND:event_btn6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn6MouseExited

    private void btn6MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn6MousePressed
    {//GEN-HEADEREND:event_btn6MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn6MousePressed

    private void btn6MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn6MouseReleased
    {//GEN-HEADEREND:event_btn6MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn6MouseReleased

    private void btn6KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn6KeyPressed
    {//GEN-HEADEREND:event_btn6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn6KeyPressed

    private void btn7MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn7MouseClicked
    {//GEN-HEADEREND:event_btn7MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7MouseClicked

    private void btn7MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn7MouseEntered
    {//GEN-HEADEREND:event_btn7MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7MouseEntered

    private void btn7MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn7MouseExited
    {//GEN-HEADEREND:event_btn7MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7MouseExited

    private void btn7MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn7MousePressed
    {//GEN-HEADEREND:event_btn7MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7MousePressed

    private void btn7MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn7MouseReleased
    {//GEN-HEADEREND:event_btn7MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7MouseReleased

    private void btn7KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn7KeyPressed
    {//GEN-HEADEREND:event_btn7KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7KeyPressed

    private void btnGuardarCambiosDepMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btnGuardarCambiosDepMouseEntered
    {//GEN-HEADEREND:event_btnGuardarCambiosDepMouseEntered
        btnGuardarCambiosDep.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosDepMouseEntered

    private void btnGuardarCambiosDepMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btnGuardarCambiosDepMouseExited
    {//GEN-HEADEREND:event_btnGuardarCambiosDepMouseExited
        btnGuardarCambiosDep.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosDepMouseExited

    private void btnGuardarCambiosDepActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnGuardarCambiosDepActionPerformed
    {//GEN-HEADEREND:event_btnGuardarCambiosDepActionPerformed
        Object itemSeleccionado = comboEditarDependencia.getSelectedItem();
        if (!(itemSeleccionado instanceof Dependencia))
        {
            Mensajes.error(this, "Por favor, seleccione una dependencia para editar.");
            return;
        }
        String nuevoNombre = txtEditarNombreDep1.getText().trim();
        String nuevoTipo = txtEditarTipoDep.getText().trim();
        if (nuevoNombre.isEmpty() || nuevoTipo.isEmpty())
        {
            Mensajes.error(this, "Los campos para el nuevo nombre y tipo no pueden estar vacíos.");
            return;
        }
        Dependencia depAEditar = (Dependencia) itemSeleccionado;
        String nombreOriginal = depAEditar.getNombre();

        if (!nuevoNombre.equalsIgnoreCase(nombreOriginal))
        {
            if (VtnPrincipal.m.buscarNodoPorRuta(new String[]
            {
                nuevoNombre
            }) != null)
            {
                Mensajes.error(this, "Ya existe una dependencia con el nombre '" + nuevoNombre + "'.");
                return;
            }
        }

        NodoML nodoAEditar = VtnPrincipal.m.buscarNodoPorRuta(new String[]
        {
            nombreOriginal
        });

        if (nodoAEditar != null)
        {
            Dependencia objDep = (Dependencia) nodoAEditar.getObj();
            objDep.setNombre(nuevoNombre);
            objDep.setTipo(nuevoTipo.charAt(0));
            nodoAEditar.setEtiqueta(nuevoNombre);
            Mensajes.exito(this, "Dependencia actualizada correctamente.");
            txtEditarNombreDep1.setText("");
            txtEditarTipoDep.setText("");

            cargarDependencias(comboEditarDependencia);
        } else
        {
            Mensajes.error(this, "Error: No se encontró la dependencia original para editar.");
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosDepActionPerformed

    private void comboHospitalEditarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_comboHospitalEditarActionPerformed
    {//GEN-HEADEREND:event_comboHospitalEditarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboHospitalEditarActionPerformed

    private void btnGuardarCambiosHospMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btnGuardarCambiosHospMouseEntered
    {//GEN-HEADEREND:event_btnGuardarCambiosHospMouseEntered
        btnGuardarCambiosHosp.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosHospMouseEntered

    private void btnGuardarCambiosHospMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btnGuardarCambiosHospMouseExited
    {//GEN-HEADEREND:event_btnGuardarCambiosHospMouseExited
        btnGuardarCambiosHosp.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosHospMouseExited

    private void btnGuardarCambiosHospActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnGuardarCambiosHospActionPerformed
    {//GEN-HEADEREND:event_btnGuardarCambiosHospActionPerformed
        Object itemDep = comboDependenciaHospitalEdt.getSelectedItem();
    Object itemHosp = comboHospitalEditar.getSelectedItem();
    if (!(itemDep instanceof Dependencia)) {
        Mensajes.error(this, "Debe seleccionar una dependencia.");
        return;
    }
    if (!(itemHosp instanceof Hospital)) {
        Mensajes.error(this, "Debe seleccionar un hospital para editar.");
        return;
    }
    String nuevoNombre = txtEditarNombreHosp.getText().trim();
    String nuevaDir = txtEditarDireccionHosp.getText().trim();

    if (nuevoNombre.isEmpty() || nuevaDir.isEmpty()) {
        Mensajes.error(this, "El nuevo nombre y la nueva dirección no pueden estar vacíos.");
        return;
    }
    Dependencia depSeleccionada = (Dependencia) itemDep;
    Hospital hospAEditar = (Hospital) itemHosp;
    String nombreOriginal = hospAEditar.getNombre();
    if (!nuevoNombre.equalsIgnoreCase(nombreOriginal)) {
        String[] rutaBusqueda = {depSeleccionada.getNombre(), nuevoNombre};
        if (VtnPrincipal.m.buscarNodoPorRuta(rutaBusqueda) != null) {
            Mensajes.error(this, "El nombre de hospital '" + nuevoNombre + "' ya existe en esta dependencia.");
            return;
        }
    }
    // Eliminamos la lógica condicional del nivel y usamos el nivel existente
    int nuevoNivel = hospAEditar.getNivel(); // Mantenemos el nivel original

    hospAEditar.setNombre(nuevoNombre);
    hospAEditar.setDir(nuevaDir);
    hospAEditar.setNivel(nuevoNivel);
    String[] rutaOriginal = {depSeleccionada.getNombre(), nombreOriginal};
    NodoML nodoAEditar = VtnPrincipal.m.buscarNodoPorRuta(rutaOriginal);
    if (nodoAEditar != null) {
        nodoAEditar.setEtiqueta(nuevoNombre);
    }
    Mensajes.exito(this, "Hospital actualizado correctamente.");
    txtEditarNombreHosp.setText("");
    txtEditarDireccionHosp.setText("");
    cargarHospitales(comboHospitalEditar, depSeleccionada);
      // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosHospActionPerformed

    private void btn8MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn8MouseClicked
    {//GEN-HEADEREND:event_btn8MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn8MouseClicked

    private void btn8MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn8MouseEntered
    {//GEN-HEADEREND:event_btn8MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn8MouseEntered

    private void btn8MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn8MouseExited
    {//GEN-HEADEREND:event_btn8MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn8MouseExited

    private void btn8MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn8MousePressed
    {//GEN-HEADEREND:event_btn8MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn8MousePressed

    private void btn8MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn8MouseReleased
    {//GEN-HEADEREND:event_btn8MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn8MouseReleased

    private void btn8KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn8KeyPressed
    {//GEN-HEADEREND:event_btn8KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn8KeyPressed

    private void comboDependenciaHospitalEdtActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_comboDependenciaHospitalEdtActionPerformed
    {//GEN-HEADEREND:event_comboDependenciaHospitalEdtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboDependenciaHospitalEdtActionPerformed

    private void comboHospitalEditarEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_comboHospitalEditarEActionPerformed
    {//GEN-HEADEREND:event_comboHospitalEditarEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboHospitalEditarEActionPerformed

    private void comboEspecialidadEdtActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_comboEspecialidadEdtActionPerformed
    {//GEN-HEADEREND:event_comboEspecialidadEdtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboEspecialidadEdtActionPerformed

    private void comboDependenciaEditarEActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_comboDependenciaEditarEActionPerformed
    {//GEN-HEADEREND:event_comboDependenciaEditarEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboDependenciaEditarEActionPerformed

    private void comboDepPacienteEditarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_comboDepPacienteEditarActionPerformed
    {//GEN-HEADEREND:event_comboDepPacienteEditarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboDepPacienteEditarActionPerformed

    private void btn10MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn10MouseClicked
    {//GEN-HEADEREND:event_btn10MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn10MouseClicked

    private void btn10MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn10MouseEntered
    {//GEN-HEADEREND:event_btn10MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn10MouseEntered

    private void btn10MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn10MouseExited
    {//GEN-HEADEREND:event_btn10MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn10MouseExited

    private void btn10MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn10MousePressed
    {//GEN-HEADEREND:event_btn10MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn10MousePressed

    private void btn10MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn10MouseReleased
    {//GEN-HEADEREND:event_btn10MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn10MouseReleased

    private void btn10KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn10KeyPressed
    {//GEN-HEADEREND:event_btn10KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn10KeyPressed

    private void btnGuardarCambiosPacienteMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btnGuardarCambiosPacienteMouseEntered
    {//GEN-HEADEREND:event_btnGuardarCambiosPacienteMouseEntered
        btnGuardarCambiosPaciente.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosPacienteMouseEntered

    private void btnGuardarCambiosPacienteMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btnGuardarCambiosPacienteMouseExited
    {//GEN-HEADEREND:event_btnGuardarCambiosPacienteMouseExited
        btnGuardarCambiosPaciente.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosPacienteMouseExited

    private void btnGuardarCambiosPacienteActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnGuardarCambiosPacienteActionPerformed
    {//GEN-HEADEREND:event_btnGuardarCambiosPacienteActionPerformed
        Object itemDep = comboDepPacienteEditar.getSelectedItem();
        Object itemHosp = comboHospPacienteEditar.getSelectedItem();
        Object itemEsp = comboEspPacienteEditar.getSelectedItem();
        Object itemPac = comboEspecialidadPacienteEditar.getSelectedItem();
        if (!(itemDep instanceof Dependencia) || !(itemHosp instanceof Hospital) || !(itemEsp instanceof Especialidad) || !(itemPac instanceof Paciente))
        {
            Mensajes.error(this, "Debe seleccionar una ruta completa (Dependencia, Hospital, Especialidad y Paciente) para editar.");
            return;
        }
        String nuevoNombre = txtEdtNomPac.getText().trim();
        if (nuevoNombre.isEmpty())
        {
            Mensajes.error(this, "El campo del nuevo nombre no puede estar vacío.");
            return;
        }
        if (grupoEstatus.getSelection() == null || grupoSexo.getSelection() == null || jDateChooser1.getDate() == null)
        {
            Mensajes.error(this, "Debe completar todos los campos del formulario (Estatus, Sexo y Vigencia).");
            return;
        }
        Dependencia dep = (Dependencia) itemDep;
        Hospital hosp = (Hospital) itemHosp;
        Especialidad esp = (Especialidad) itemEsp;
        Paciente pacAEditar = (Paciente) itemPac;
        String nombreOriginal = pacAEditar.getNombre();
        if (!nuevoNombre.equalsIgnoreCase(nombreOriginal))
        {
            String[] rutaBusqueda =
            {
                dep.getNombre(), hosp.getNombre(), esp.getNombre(), nuevoNombre
            };
            if (VtnPrincipal.m.buscarNodoPorRuta(rutaBusqueda) != null)
            {
                Mensajes.error(this, "Ya existe un paciente con el nombre '" + nuevoNombre + "' en esta especialidad.");
                return;
            }
        }
        char nuevoStatus = radioActivo.isSelected() ? 'A' : 'I';
        char nuevoSexo = jRadioHombre.isSelected() ? 'M' : 'F';
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
        String nuevaVigencia = sdf.format(jDateChooser1.getDate());
        pacAEditar.setNombre(nuevoNombre);
        pacAEditar.setStatus(nuevoStatus);
        pacAEditar.setSexo(nuevoSexo);
        pacAEditar.setVigencia(nuevaVigencia);
        String[] rutaOriginal =
        {
            dep.getNombre(), hosp.getNombre(), esp.getNombre(), nombreOriginal
        };
        NodoML nodoAEditar = VtnPrincipal.m.buscarNodoPorRuta(rutaOriginal);
        if (nodoAEditar != null)
        {
            nodoAEditar.setEtiqueta(nuevoNombre);
        }
        Mensajes.exito(this, "Paciente actualizado correctamente.");
        CtrlInterfaz.limpia(txtEdtNomPac);
        grupoEstatus.clearSelection();
        grupoSexo.clearSelection();
        jDateChooser1.setDate(null);
        cargarPacientes(comboEspecialidadPacienteEditar, dep, hosp, esp);  // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosPacienteActionPerformed

    private void btnGuardarCambiosEspecialidadMouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btnGuardarCambiosEspecialidadMouseEntered
    {//GEN-HEADEREND:event_btnGuardarCambiosEspecialidadMouseEntered
        btnGuardarCambiosEspecialidad.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosEspecialidadMouseEntered

    private void btnGuardarCambiosEspecialidadMouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btnGuardarCambiosEspecialidadMouseExited
    {//GEN-HEADEREND:event_btnGuardarCambiosEspecialidadMouseExited
        btnGuardarCambiosEspecialidad.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosEspecialidadMouseExited

    private void btnGuardarCambiosEspecialidadActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_btnGuardarCambiosEspecialidadActionPerformed
    {//GEN-HEADEREND:event_btnGuardarCambiosEspecialidadActionPerformed
        Object itemDep = comboDependenciaEditarE.getSelectedItem();
        Object itemHosp = comboHospitalEditarE.getSelectedItem();
        Object itemEsp = comboEspecialidadEdt.getSelectedItem();
        if (!(itemDep instanceof Dependencia) || !(itemHosp instanceof Hospital) || !(itemEsp instanceof Especialidad))
        {
            Mensajes.error(this, "Debe seleccionar una ruta completa (Dependencia, Hospital y Especialidad) para editar.");
            return;
        }

        String nuevoNombre = txtNomEspecialidadEdt.getText().trim();
        String nuevasCamas = txtNumCamasEdt.getText().trim();
        String nuevosMedicos = txtNumMedicosEdt.getText().trim();

        if (nuevoNombre.isEmpty() || nuevasCamas.isEmpty() || nuevosMedicos.isEmpty())
        {
            Mensajes.error(this, "Ninguno de los campos de edición puede estar vacío.");
            return;
        }
        Dependencia depSeleccionada = (Dependencia) itemDep;
        Hospital hospSeleccionado = (Hospital) itemHosp;
        Especialidad espAEditar = (Especialidad) itemEsp;
        String nombreOriginal = espAEditar.getNombre();
        if (hospSeleccionado.getNivel() < 3
                && (nuevoNombre.equalsIgnoreCase("Neurocirugia") || nuevoNombre.equalsIgnoreCase("Oncologia")))
        {
            Mensajes.error(this, "Las especialidades 'Neurocirugia' y 'Oncologia' solo pueden existir en hospitales de Nivel 3.");
            return;
        }
        if (!nuevoNombre.equalsIgnoreCase(nombreOriginal))
        {
            String[] rutaBusqueda =
            {
                depSeleccionada.getNombre(), hospSeleccionado.getNombre(), nuevoNombre
            };
            if (VtnPrincipal.m.buscarNodoPorRuta(rutaBusqueda) != null)
            {
                Mensajes.error(this, "La especialidad '" + nuevoNombre + "' ya existe en este hospital.");
                return;
            }
        }
        try
        {
            espAEditar.setNombre(nuevoNombre);
            espAEditar.setnCamas(Integer.parseInt(nuevasCamas));
            espAEditar.setnMedicos(Integer.parseInt(nuevosMedicos));
            String[] rutaOriginal =
            {
                depSeleccionada.getNombre(), hospSeleccionado.getNombre(), nombreOriginal
            };
            NodoML nodoAEditar = VtnPrincipal.m.buscarNodoPorRuta(rutaOriginal);
            if (nodoAEditar != null)
            {
                nodoAEditar.setEtiqueta(nuevoNombre);
            }

        } catch (NumberFormatException e)
        {
            Mensajes.error(this, "El número de camas y médicos debe ser un valor numérico válido.");
            return;
        }
        Mensajes.exito(this, "Especialidad actualizada correctamente.");
        CtrlInterfaz.limpia(txtNomEspecialidadEdt, txtNumCamasEdt, txtNumMedicosEdt);
        cargarEspecialidades(comboEspecialidadEdt, depSeleccionada, hospSeleccionado);        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarCambiosEspecialidadActionPerformed

    private void btn11MouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn11MouseClicked
    {//GEN-HEADEREND:event_btn11MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn11MouseClicked

    private void btn11MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn11MouseEntered
    {//GEN-HEADEREND:event_btn11MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btn11MouseEntered

    private void btn11MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn11MouseExited
    {//GEN-HEADEREND:event_btn11MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_btn11MouseExited

    private void btn11MousePressed(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn11MousePressed
    {//GEN-HEADEREND:event_btn11MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn11MousePressed

    private void btn11MouseReleased(java.awt.event.MouseEvent evt)//GEN-FIRST:event_btn11MouseReleased
    {//GEN-HEADEREND:event_btn11MouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_btn11MouseReleased

    private void btn11KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_btn11KeyPressed
    {//GEN-HEADEREND:event_btn11KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn11KeyPressed

    private void jRadioHombreActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jRadioHombreActionPerformed
    {//GEN-HEADEREND:event_jRadioHombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioHombreActionPerformed

    private void txtEditarNombreDep1ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_txtEditarNombreDep1ActionPerformed
    {//GEN-HEADEREND:event_txtEditarNombreDep1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarNombreDep1ActionPerformed

    private void txtEditarNombreDep1KeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEditarNombreDep1KeyPressed
    {//GEN-HEADEREND:event_txtEditarNombreDep1KeyPressed
        Validaciones.enterCadenaNoVacia(this, evt, txtEditarNombreDep1, txtEditarTipoDep);        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarNombreDep1KeyPressed

    private void txtEditarTipoDepKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEditarTipoDepKeyPressed
    {//GEN-HEADEREND:event_txtEditarTipoDepKeyPressed
        Validaciones.enterCadenaNoVacia(this, evt, txtEditarTipoDep, btnGuardarCambiosDep);        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarTipoDepKeyPressed

    private void txtEditarNombreHospKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEditarNombreHospKeyPressed
    {//GEN-HEADEREND:event_txtEditarNombreHospKeyPressed
        Validaciones.enterCadenaNoVacia(this, evt, txtEditarNombreHosp, txtEditarDireccionHosp);        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarNombreHospKeyPressed

    private void txtEditarDireccionHospKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEditarDireccionHospKeyPressed
    {//GEN-HEADEREND:event_txtEditarDireccionHospKeyPressed
        Validaciones.enterCadenaNoVacia(this, evt, txtEditarDireccionHosp, btnGuardarCambiosHosp);        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarDireccionHospKeyPressed

    private void txtNomEspecialidadEdtKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtNomEspecialidadEdtKeyPressed
    {//GEN-HEADEREND:event_txtNomEspecialidadEdtKeyPressed
        Validaciones.enterCadenaNoVacia(this, evt, txtNomEspecialidadEdt, txtNumCamasEdt);        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomEspecialidadEdtKeyPressed

    private void txtNumCamasEdtKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtNumCamasEdtKeyPressed
    {//GEN-HEADEREND:event_txtNumCamasEdtKeyPressed
        Validaciones.enterEntero(this, evt, txtNumCamasEdt, txtNumMedicosEdt);      // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumCamasEdtKeyPressed

    private void txtNumMedicosEdtKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtNumMedicosEdtKeyPressed
    {//GEN-HEADEREND:event_txtNumMedicosEdtKeyPressed
        Validaciones.enterEntero(this, evt, txtNumMedicosEdt, btnGuardarCambiosHosp);      // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumMedicosEdtKeyPressed

    private void txtEdtNomPacKeyPressed(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEdtNomPacKeyPressed
    {//GEN-HEADEREND:event_txtEdtNomPacKeyPressed
        Validaciones.enterCadenaNoVacia(this, evt, txtEdtNomPac, jDateChooser1);        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEdtNomPacKeyPressed

    private void txtEdtNomPacActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_txtEdtNomPacActionPerformed
    {//GEN-HEADEREND:event_txtEdtNomPacActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEdtNomPacActionPerformed

    private void txtEditarNombreDep1KeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEditarNombreDep1KeyTyped
    {//GEN-HEADEREND:event_txtEditarNombreDep1KeyTyped
        Validaciones.validaAlfabeticos(evt, 50, txtEditarNombreDep1.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarNombreDep1KeyTyped

    private void txtEditarTipoDepKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEditarTipoDepKeyTyped
    {//GEN-HEADEREND:event_txtEditarTipoDepKeyTyped
        Validaciones.validaAlfabeticos(evt, 20, txtEditarTipoDep.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarTipoDepKeyTyped

    private void txtEditarNombreHospKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEditarNombreHospKeyTyped
    {//GEN-HEADEREND:event_txtEditarNombreHospKeyTyped
        Validaciones.validaAlfanumerico(evt, 50, txtEditarNombreHosp.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarNombreHospKeyTyped

    private void txtEditarDireccionHospKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEditarDireccionHospKeyTyped
    {//GEN-HEADEREND:event_txtEditarDireccionHospKeyTyped
        Validaciones.validaAlfanumerico(evt, 80, txtEditarDireccionHosp.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEditarDireccionHospKeyTyped

    private void txtNomEspecialidadEdtKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtNomEspecialidadEdtKeyTyped
    {//GEN-HEADEREND:event_txtNomEspecialidadEdtKeyTyped
        Validaciones.validaAlfabeticos(evt, 40, txtNomEspecialidadEdt.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomEspecialidadEdtKeyTyped

    private void txtNumCamasEdtKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtNumCamasEdtKeyTyped
    {//GEN-HEADEREND:event_txtNumCamasEdtKeyTyped
        Validaciones.validaEntero(evt, 3, txtNumCamasEdt.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumCamasEdtKeyTyped

    private void txtNumMedicosEdtKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtNumMedicosEdtKeyTyped
    {//GEN-HEADEREND:event_txtNumMedicosEdtKeyTyped
        Validaciones.validaEntero(evt, 3, txtNumMedicosEdt.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumMedicosEdtKeyTyped

    private void comboEspecialidadPacienteEditarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_comboEspecialidadPacienteEditarActionPerformed
    {//GEN-HEADEREND:event_comboEspecialidadPacienteEditarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboEspecialidadPacienteEditarActionPerformed

    private void txtEdtNomPacKeyTyped(java.awt.event.KeyEvent evt)//GEN-FIRST:event_txtEdtNomPacKeyTyped
    {//GEN-HEADEREND:event_txtEdtNomPacKeyTyped
        Validaciones.validaAlfabeticos(evt, 60, txtEdtNomPac.getText());
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEdtNomPacKeyTyped

    private void txtNomEspecialidadEdtActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_txtNomEspecialidadEdtActionPerformed
    {//GEN-HEADEREND:event_txtNomEspecialidadEdtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomEspecialidadEdtActionPerformed

    private void comboHospPacienteEditarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_comboHospPacienteEditarActionPerformed
    {//GEN-HEADEREND:event_comboHospPacienteEditarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboHospPacienteEditarActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt)//GEN-FIRST:event_formWindowClosing
    {//GEN-HEADEREND:event_formWindowClosing
        System.out.println("Guardando . . .");
        ManipulaArchivos.guardar(VtnPrincipal.m, "multilista.dat");
        ManipulaArchivos.guardar(VtnPrincipal.listaR, "listaRemodelacion.dat");
        ManipulaArchivos.guardar(VtnPrincipal.b, "bicola.dat");
    }//GEN-LAST:event_formWindowClosing

    private void jButton8MouseEntered(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton8MouseEntered
    {//GEN-HEADEREND:event_jButton8MouseEntered
        jButton8.setBackground(Color.red);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8MouseEntered

    private void jButton8MouseExited(java.awt.event.MouseEvent evt)//GEN-FIRST:event_jButton8MouseExited
    {//GEN-HEADEREND:event_jButton8MouseExited
        jButton8.setBackground(new Color(204, 66, 88));        // TODO add your handling code here:
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8MouseExited

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButton8ActionPerformed
    {//GEN-HEADEREND:event_jButton8ActionPerformed
        String s = "=== MULTILISTA ===\n" + VtnPrincipal.m.desp(VtnPrincipal.m.getR(), "") + "\n=== LISTA DE REMODELACION ===\n" + Mtd.getInfoLDR(VtnPrincipal.listaR.getR());
        new VtnImpresiones("Datos", s).setVisible(true);
    }//GEN-LAST:event_jButton8ActionPerformed
    private void cargarDependencias(javax.swing.JComboBox combo)
    {
        combo.removeAllItems();
        combo.addItem("Seleccione una...");
        NodoML actual = VtnPrincipal.m.getR();
        while (actual != null)
        {
            if (actual.getObj() instanceof Dependencia)
            {
                combo.addItem(actual.getObj());
            }
            actual = actual.getSig();
        }
    }

    private void cargarHospitales(javax.swing.JComboBox combo, Dependencia dep)
    {
        combo.removeAllItems();
        combo.addItem("Seleccione uno...");
        if (dep != null)
        {
            String[] ruta =
            {
                dep.getNombre()
            };
            NodoML nodoDep = VtnPrincipal.m.buscarNodoPorRuta(ruta);
            if (nodoDep != null && nodoDep.getAbj() != null)
            {
                NodoML hospitalActual = nodoDep.getAbj();
                while (hospitalActual != null)
                {
                    if (hospitalActual.getObj() instanceof Hospital)
                    {
                        combo.addItem(hospitalActual.getObj());
                    }
                    hospitalActual = hospitalActual.getSig();
                }
            }
        }
    }

    private void cargarEspecialidades(javax.swing.JComboBox combo, Dependencia dep, Hospital hosp)
    {
        combo.removeAllItems();
        combo.addItem("Seleccione una...");
        if (dep != null && hosp != null)
        {
            String[] ruta =
            {
                dep.getNombre(), hosp.getNombre()
            };
            NodoML nodoHosp = VtnPrincipal.m.buscarNodoPorRuta(ruta);
            if (nodoHosp != null && nodoHosp.getAbj() != null)
            {
                NodoML especialidadActual = nodoHosp.getAbj();
                while (especialidadActual != null)
                {
                    if (especialidadActual.getObj() instanceof Especialidad)
                    {
                        combo.addItem(especialidadActual.getObj());
                    }
                    especialidadActual = especialidadActual.getSig();
                }
            }
        }
    }

    private void cargarPacientes(javax.swing.JComboBox combo, Dependencia dep, Hospital hosp, Especialidad esp)
    {
        combo.removeAllItems();
        combo.addItem("Seleccione uno...");
        if (dep != null && hosp != null && esp != null)
        {
            String[] ruta =
            {
                dep.getNombre(), hosp.getNombre(), esp.getNombre()
            };
            NodoML nodoEsp = VtnPrincipal.m.buscarNodoPorRuta(ruta);
            if (nodoEsp != null && nodoEsp.getAbj() != null)
            {
                NodoML pacienteActual = nodoEsp.getAbj();
                while (pacienteActual != null)
                {
                    if (pacienteActual.getObj() instanceof Paciente)
                    {
                        combo.addItem(pacienteActual.getObj());
                    }
                    pacienteActual = pacienteActual.getSig();
                }
            }
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[])
    {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try
        {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels())
            {
                if ("Nimbus".equals(info.getName()))
                {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex)
        {
            java.util.logging.Logger.getLogger(VtnEdt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex)
        {
            java.util.logging.Logger.getLogger(VtnEdt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex)
        {
            java.util.logging.Logger.getLogger(VtnEdt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex)
        {
            java.util.logging.Logger.getLogger(VtnEdt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            public void run()
            {
                new VtnEdt().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel btn1;
    private javax.swing.JPanel btn10;
    private javax.swing.JPanel btn11;
    private javax.swing.JPanel btn2;
    private javax.swing.JPanel btn3;
    private javax.swing.JPanel btn4;
    private javax.swing.JPanel btn5;
    private javax.swing.JPanel btn6;
    private javax.swing.JPanel btn7;
    private javax.swing.JPanel btn8;
    private javax.swing.JButton btnGuardarCambiosDep;
    private javax.swing.JButton btnGuardarCambiosEspecialidad;
    private javax.swing.JButton btnGuardarCambiosHosp;
    private javax.swing.JButton btnGuardarCambiosPaciente;
    private javax.swing.JComboBox<String> comboDepPacienteEditar;
    private javax.swing.JComboBox<String> comboDependenciaEditarE;
    private javax.swing.JComboBox<String> comboDependenciaHospitalEdt;
    private javax.swing.JComboBox<String> comboEditarDependencia;
    private javax.swing.JComboBox<String> comboEspPacienteEditar;
    private javax.swing.JComboBox<String> comboEspecialidadEdt;
    private javax.swing.JComboBox<String> comboEspecialidadPacienteEditar;
    private javax.swing.JComboBox<String> comboHospPacienteEditar;
    private javax.swing.JComboBox<String> comboHospitalEditar;
    private javax.swing.JComboBox<String> comboHospitalEditarE;
    private javax.swing.ButtonGroup grupoEstatus;
    private javax.swing.ButtonGroup grupoSexo;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton8;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JRadioButton jRadioHombre;
    private javax.swing.JRadioButton jRadioMujer;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JRadioButton radioActivo;
    private javax.swing.JRadioButton radioInactivo;
    private javax.swing.JTextField txtEditarDireccionHosp;
    private javax.swing.JTextField txtEditarNombreDep1;
    private javax.swing.JTextField txtEditarNombreHosp;
    private javax.swing.JTextField txtEditarTipoDep;
    private javax.swing.JTextField txtEdtNomPac;
    private javax.swing.JTextField txtNomEspecialidadEdt;
    private javax.swing.JTextField txtNumCamasEdt;
    private javax.swing.JTextField txtNumMedicosEdt;
    // End of variables declaration//GEN-END:variables
}
