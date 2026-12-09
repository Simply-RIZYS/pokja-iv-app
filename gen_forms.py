#!/usr/bin/env python3
"""Generator form NetBeans (.form + .java) untuk aplikasi Pokja IV.

Satu spesifikasi komponen dipakai untuk membangkitkan DUA berkas sekaligus
(.form dan .java), sehingga nama komponen, properti, dan layout di keduanya
selalu konsisten. Berkas .form yang dihasilkan memakai format yang sama
dengan yang ditulis NetBeans GUI Builder, jadi bisa dibuka dan diubah
di Design view.

Layout yang dipakai hanya BorderLayout, FlowLayout, dan GridLayout
(supaya .form tetap sederhana dan mudah dibaca) plus JTabbedPane
dan JScrollPane.
"""
import os
from xml.sax.saxutils import escape

OUT = os.path.join(os.path.dirname(os.path.abspath(__file__)),
                   "src/main/java/com/mycompany/pokjaiv/ui")

# ---------------------------------------------------------------- helpers
# Spesifikasi komponen:
#   cls        : nama kelas Swing, mis. "javax.swing.JLabel"
#   name       : nama variabel
#   props      : dict nama_properti -> (jenis, nilai)
#                jenis: "str" | "int" | "bool" | "font" | "combo" | "table"
#   layout     : ("border",) | ("flow", align) | ("grid", rows, cols, h, v)
#                | ("tabs",) | ("scroll",) | None
#   constraint : ("border", arah) | ("tab", judul) | None
#   children   : list spesifikasi anak (untuk container)
#   events     : list nama handler actionPerformed


def comp(cls, name, props=None, layout=None, constraint=None,
         children=None, events=None):
    return {"cls": cls, "name": name, "props": props or {},
            "layout": layout, "constraint": constraint,
            "children": children or [], "events": events or []}


def short(cls):
    return cls.split(".")[-1]


# ---------------------------------------------------------------- .form
def form_prop(name, kind, value, depth):
    ind = "  " * depth
    if kind == "str":
        return (f'{ind}<Property name="{name}" type="java.lang.String" '
                f'value="{escape(value, {chr(34): "&quot;"})}"/>\n')
    if kind == "int":
        return (f'{ind}<Property name="{name}" type="int" '
                f'value="{value}"/>\n')
    if kind == "align":
        return (f'{ind}<Property name="{name}" type="int" '
                f'value="0"/>\n')
    if kind == "color":
        # PENTING: ColorEditor NetBeans membaca nilai rgb sebagai HEKSADESIMAL
        # (Integer.parseInt(v, 16)) dan menulisnya via Integer.toHexString.
        # Nilai desimal seperti "136" akan dibaca 0x136 = 310 -> error
        # "Cannot read the property value" di Design view.
        r, g, b = value
        return (f'{ind}<Property name="{name}" type="java.awt.Color" '
                f'editor="org.netbeans.beaninfo.editors.ColorEditor">\n'
                f'{ind}  <Color blue="{b:x}" green="{g:x}" red="{r:x}" type="rgb"/>\n'
                f'{ind}</Property>\n')
    if kind == "bool":
        return (f'{ind}<Property name="{name}" type="boolean" '
                f'value="{str(value).lower()}"/>\n')
    if kind == "font":
        fname, size, style = value
        return (f'{ind}<Property name="{name}" type="java.awt.Font" '
                f'editor="org.netbeans.beaninfo.editors.FontEditor">\n'
                f'{ind}  <Font name="{fname}" size="{size}" style="{style}"/>\n'
                f'{ind}</Property>\n')
    if kind == "combo":
        items = "".join(
            f'{ind}    <StringItem index="{i}" value="{escape(v, {chr(34): "&quot;"})}"/>\n'
            for i, v in enumerate(value))
        return (f'{ind}<Property name="{name}" type="javax.swing.ComboBoxModel" '
                f'editor="org.netbeans.modules.form.editors2.ComboBoxModelEditor">\n'
                f'{ind}  <StringArray count="{len(value)}">\n{items}'
                f'{ind}  </StringArray>\n{ind}</Property>\n')
    if kind == "table":
        cols = "".join(
            f'{ind}    <Column editable="false" title="{escape(c, {chr(34): "&quot;"})}" '
            f'type="java.lang.Object"/>\n' for c in value)
        return (f'{ind}<Property name="{name}" type="javax.swing.table.TableModel" '
                f'editor="org.netbeans.modules.form.editors2.TableModelEditor">\n'
                f'{ind}  <Table columnCount="{len(value)}" rowCount="0">\n{cols}'
                f'{ind}  </Table>\n{ind}</Property>\n')
    raise ValueError(kind)


def form_layout(layout, depth):
    ind = "  " * depth
    if layout[0] == "border":
        return (f'{ind}<Layout class="org.netbeans.modules.form.compat2.layouts.DesignBorderLayout">\n'
                f'{ind}  <Property name="horizontalGap" type="int" value="0"/>\n'
                f'{ind}  <Property name="verticalGap" type="int" value="0"/>\n'
                f'{ind}</Layout>\n')
    if layout[0] == "flow":
        align = {"LEFT": 0, "CENTER": 1, "RIGHT": 2}[layout[1]]
        return (f'{ind}<Layout class="org.netbeans.modules.form.compat2.layouts.DesignFlowLayout">\n'
                f'{ind}  <Property name="alignment" type="int" value="{align}"/>\n'
                f'{ind}  <Property name="horizontalGap" type="int" value="5"/>\n'
                f'{ind}  <Property name="verticalGap" type="int" value="5"/>\n'
                f'{ind}</Layout>\n')
    if layout[0] == "grid":
        _, rows, cols, h, v = layout
        return (f'{ind}<Layout class="org.netbeans.modules.form.compat2.layouts.DesignGridLayout">\n'
                f'{ind}  <Property name="columns" type="int" value="{cols}"/>\n'
                f'{ind}  <Property name="rows" type="int" value="{rows}"/>\n'
                f'{ind}  <Property name="horizontalGap" type="int" value="{h}"/>\n'
                f'{ind}  <Property name="verticalGap" type="int" value="{v}"/>\n'
                f'{ind}</Layout>\n')
    if layout[0] == "tabs":
        # Nama legacy yang benar (tabel layout31Names di GandalfPersistenceManager):
        # "DesignTabbedPaneLayout" TIDAK ADA di tabel -> "No layout support was found".
        return f'{ind}<Layout class="org.netbeans.modules.form.compat2.layouts.support.JTabbedPaneSupportLayout"/>\n'
    if layout[0] == "scroll":
        return (f'{ind}<Layout class="org.netbeans.modules.form.compat2.layouts.'
                f'support.JScrollPaneSupportLayout"/>\n')
    raise ValueError(layout)


def form_constraint(node, depth):
    c = node["constraint"]
    if c is None:
        return ""
    ind = "  " * depth
    if c[0] == "border":
        return (f'{ind}<Constraints>\n'
                f'{ind}  <Constraint layoutClass="org.netbeans.modules.form.compat2.layouts.DesignBorderLayout" '
                f'value="org.netbeans.modules.form.compat2.layouts.DesignBorderLayout$BorderConstraintsDescription">\n'
                f'{ind}    <BorderConstraints direction="{c[1]}"/>\n'
                f'{ind}  </Constraint>\n{ind}</Constraints>\n')
    if c[0] == "tab":
        # Format persis seperti yang ditulis NetBeans sendiri (saveConstraints):
        # elemen <JTabbedPaneConstraints tabName toolTip> + Property tabTitle di dalamnya.
        return (f'{ind}<Constraints>\n'
                f'{ind}  <Constraint layoutClass="org.netbeans.modules.form.compat2.layouts.support.JTabbedPaneSupportLayout" '
                f'value="org.netbeans.modules.form.compat2.layouts.support.JTabbedPaneSupportLayout$JTabbedPaneConstraintsDescription">\n'
                f'{ind}    <JTabbedPaneConstraints tabName="{escape(c[1], {chr(34): "&quot;"})}" toolTip="">\n'
                f'{ind}      <Property name="tabTitle" type="java.lang.String" value="{escape(c[1], {chr(34): "&quot;"})}"/>\n'
                f'{ind}    </JTabbedPaneConstraints>\n'
                f'{ind}  </Constraint>\n{ind}</Constraints>\n')
    raise ValueError(c)


def form_node(node, depth):
    ind = "  " * depth
    is_container = bool(node["children"]) or node["layout"] is not None
    tag = "Container" if is_container else "Component"
    out = [f'{ind}<{tag} class="{node["cls"]}" name="{node["name"]}">\n']
    # File .form asli NetBeans TIDAK menulis properti "layout" di <Properties>;
    # layout hanya dicatat lewat elemen <Layout>. (Dulu ditulis ganda di sini.)
    if node["props"]:
        out.append(f'{ind}  <Properties>\n')
        for pname, (kind, value) in node["props"].items():
            out.append(form_prop(pname, kind, value, depth + 2))
        out.append(f'{ind}  </Properties>\n')
    out.append(form_constraint(node, depth + 1))
    if node["layout"] is not None:
        out.append(form_layout(node["layout"], depth + 1))
    if node["events"]:
        out.append(f'{ind}  <Events>\n')
        for handler in node["events"]:
            out.append(f'{ind}    <EventHandler event="actionPerformed" '
                       f'listener="java.awt.event.ActionListener" '
                       f'parameters="java.awt.event.ActionEvent" '
                       f'handler="{handler}"/>\n')
        out.append(f'{ind}  </Events>\n')
    if node["children"]:
        out.append(f'{ind}  <SubComponents>\n')
        for child in node["children"]:
            out.append(form_node(child, depth + 2))
        out.append(f'{ind}  </SubComponents>\n')
    out.append(f'{ind}</{tag}>\n')
    return "".join(out)


def form_file(title, root_children, root_layout, preferred_size=None):
    out = ['<?xml version="1.0" encoding="UTF-8" ?>\n\n']
    out.append('<Form version="1.3" maxVersion="1.9" '
               'type="org.netbeans.modules.form.forminfo.JFrameFormInfo">\n')
    out.append('  <Properties>\n')
    out.append('    <Property name="defaultCloseOperation" type="int" value="3"/>\n')
    out.append(f'    <Property name="title" type="java.lang.String" '
               f'value="{escape(title, {chr(34): "&quot;"})}"/>\n')
    if preferred_size is not None:
        w, h = preferred_size
        out.append('    <Property name="preferredSize" type="java.awt.Dimension" '
                   'editor="org.netbeans.beaninfo.editors.DimensionEditor">\n')
        out.append(f'      <Dimension value="[{w}, {h}]"/>\n')
        out.append('    </Property>\n')
    out.append('  </Properties>\n')
    out.append('  <SyntheticProperties>\n')
    out.append('    <SyntheticProperty name="formSizePolicy" type="int" value="1"/>\n')
    out.append('    <SyntheticProperty name="generateCenter" type="boolean" value="true"/>\n')
    out.append('  </SyntheticProperties>\n')
    out.append('  <AuxValues>\n')
    out.append('    <AuxValue name="FormSettings_autoResourcing" type="java.lang.Integer" value="0"/>\n')
    out.append('    <AuxValue name="FormSettings_autoSetComponentName" type="java.lang.Boolean" value="false"/>\n')
    out.append('    <AuxValue name="FormSettings_generateFQN" type="java.lang.Boolean" value="true"/>\n')
    out.append('    <AuxValue name="FormSettings_generateMnemonicsCode" type="java.lang.Boolean" value="false"/>\n')
    out.append('    <AuxValue name="FormSettings_i18nAutoMode" type="java.lang.Boolean" value="false"/>\n')
    out.append('    <AuxValue name="FormSettings_layoutCodeTarget" type="java.lang.Integer" value="1"/>\n')
    out.append('    <AuxValue name="FormSettings_listenerGenerationStyle" type="java.lang.Integer" value="3"/>\n')
    out.append('    <AuxValue name="FormSettings_variablesLocal" type="java.lang.Boolean" value="false"/>\n')
    out.append('    <AuxValue name="FormSettings_variablesModifier" type="java.lang.Integer" value="2"/>\n')
    out.append('  </AuxValues>\n')
    out.append(form_layout(root_layout, 1))
    out.append('  <SubComponents>\n')
    for child in root_children:
        out.append(form_node(child, 2))
    out.append('  </SubComponents>\n')
    out.append('</Form>\n')
    return "".join(out)


# ---------------------------------------------------------------- .java
def java_layout_code(layout):
    if layout[0] == "border":
        return "new java.awt.BorderLayout()"
    if layout[0] == "flow":
        return f"new java.awt.FlowLayout(java.awt.FlowLayout.{layout[1]})"
    if layout[0] == "grid":
        _, rows, cols, h, v = layout
        return f"new java.awt.GridLayout({rows}, {cols}, {h}, {v})"
    raise ValueError(layout)


def java_prop_code(var, pname, kind, value):
    if kind == "str":
        return f'{var}.set{cap(pname)}("{jstr(value)}");'
    if kind == "int":
        return f'{var}.set{cap(pname)}({value});'
    if kind == "align":
        return f'{var}.set{cap(pname)}(javax.swing.SwingConstants.CENTER);'
    if kind == "color":
        r, g, b = value
        return f'{var}.set{cap(pname)}(new java.awt.Color({r}, {g}, {b}));'
    if kind == "bool":
        return f'{var}.set{cap(pname)}({str(value).lower()});'
    if kind == "font":
        fname, size, style = value
        return (f'{var}.setFont(new java.awt.Font("{fname}", {style}, {size}));')
    if kind == "combo":
        items = ", ".join(f'"{jstr(v)}"' for v in value)
        return (f'{var}.setModel(new javax.swing.DefaultComboBoxModel<>'
                f'(new String[] {{ {items} }}));')
    if kind == "table":
        cols = ", ".join(f'"{jstr(c)}"' for c in value)
        falses = ", ".join(["false"] * len(value))
        return (f'{var}.setModel(new javax.swing.table.DefaultTableModel(\n'
                f'            new Object [] [] {{\n\n            }},\n'
                f'            new String [] {{\n                {cols}\n            }}\n'
                f'        ) {{\n'
                f'            boolean[] canEdit = new boolean [] {{\n                {falses}\n            }};\n\n'
                f'            public boolean isCellEditable(int rowIndex, int columnIndex) {{\n'
                f'                return canEdit [columnIndex];\n'
                f'            }}\n        }});')
    raise ValueError(kind)


def cap(name):
    return name[0].upper() + name[1:]


def jstr(s):
    return s.replace("\\", "\\\\").replace('"', '\\"')


def collect_vars(node, acc):
    acc.append(node)
    for child in node["children"]:
        collect_vars(child, acc)
    return acc


def java_configure(node, ind):
    var = node["name"]
    lines = []
    for pname, (kind, value) in node["props"].items():
        lines.append(ind + java_prop_code(var, pname, kind, value))
    for handler in node["events"]:
        lines.append(ind + f'{var}.addActionListener(new java.awt.event.ActionListener() {{')
        lines.append(ind + '    public void actionPerformed(java.awt.event.ActionEvent evt) {')
        lines.append(ind + f'        {handler}(evt);')
        lines.append(ind + '    }')
        lines.append(ind + '});')
    layout = node["layout"]
    if layout is not None and layout[0] not in ("tabs", "scroll"):
        lines.append(ind + f'{var}.setLayout({java_layout_code(layout)});')
    for child in node["children"]:
        lines.extend(java_configure(child, ind))
        c = child["constraint"]
        if child["cls"] == "javax.swing.JTable" and layout == ("scroll",):
            lines.append(ind + f'{var}.setViewportView({child["name"]});')
        elif layout == ("tabs",):
            lines.append(ind + f'{var}.addTab("{jstr(c[1])}", {child["name"]});')
        elif c is not None and c[0] == "border":
            lines.append(ind + f'{var}.add({child["name"]}, java.awt.BorderLayout.{c[1].upper()});')
        else:
            lines.append(ind + f'{var}.add({child["name"]});')
    return lines


def java_file(package, classname, title, root_children, root_layout,
              custom_code, extra_members="", imports=None, preferred_size=None):
    all_nodes = []
    for child in root_children:
        collect_vars(child, all_nodes)
    lines = []
    lines.append(f"package {package};\n")
    for imp in (imports or []):
        lines.append(f"import {imp};")
    lines.append("import javax.swing.JOptionPane;")
    lines.append("import javax.swing.table.DefaultTableModel;\n")
    lines.append(f"public class {classname} extends javax.swing.JFrame {{")
    if extra_members:
        lines.append(extra_members)
    lines.append("    /** Membuat frame baru. */")
    ctor = custom_code.get("constructor", "")
    lines.append(ctor)
    if custom_code.get("methods"):
        lines.append(custom_code["methods"])
    lines.append("    @SuppressWarnings(\"unchecked\")")
    lines.append("    // <editor-fold defaultstate=\"collapsed\" desc=\"Generated Code\">//GEN-BEGIN:initComponents")
    lines.append("    private void initComponents() {")
    for node in all_nodes:
        if node['cls'] == "javax.swing.JComboBox":
            lines.append(f"        {node['name']} = new javax.swing.JComboBox<>();")
        else:
            lines.append(f"        {node['name']} = new {node['cls']}();")
    lines.append("")
    lines.append("        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);")
    lines.append(f"        setTitle(\"{jstr(title)}\");")
    if preferred_size is not None:
        lines.append(f"        setPreferredSize(new java.awt.Dimension({preferred_size[0]}, {preferred_size[1]}));")
    lines.append(f"        getContentPane().setLayout({java_layout_code(root_layout)});")
    for child in root_children:
        lines.extend(java_configure(child, "        "))
        c = child["constraint"]
        if c is not None and c[0] == "border":
            lines.append(f"        getContentPane().add({child['name']}, java.awt.BorderLayout.{c[1].upper()});")
        else:
            lines.append(f"        getContentPane().add({child['name']});")
    lines.append("")
    lines.append("        pack();")
    lines.append("        setLocationRelativeTo(null);")
    lines.append("    }// </editor-fold>//GEN-END:initComponents")
    lines.append("")
    lines.append("    // Variables declaration - do not modify//GEN-BEGIN:variables")
    for node in all_nodes:
        if node['cls'] == "javax.swing.JComboBox":
            lines.append(f"    private javax.swing.JComboBox<String> {node['name']};")
        else:
            lines.append(f"    private {node['cls']} {node['name']};")
    lines.append("    // End of variables declaration//GEN-END:variables")
    lines.append("}")
    return "\n".join(lines) + "\n"


# ================================================================ spesifikasi

# Warna tampilan (sesuai contoh Dashboard Petugas)
BIRU_HEADER = (30, 136, 201)   # biru header
MERAH_LOGOUT = (229, 57, 53)  # merah tombol Logout
HIJAU_SIMPAN = (67, 160, 71)  # hijau tombol Simpan
PUTIH = (255, 255, 255)

def field_comp(key, prefix, kind, options=None):
    if kind == "text":
        return comp("javax.swing.JTextField", f"txt{key}{prefix}")
    if kind == "ro":
        return comp("javax.swing.JTextField", f"txt{key}{prefix}",
                    props={"editable": ("bool", False)})
    if kind == "pass":
        return comp("javax.swing.JPasswordField", f"txt{key}{prefix}")
    if kind == "combo":
        return comp("javax.swing.JComboBox", f"cmb{key}{prefix}",
                    props={"model": ("combo", options)})
    raise ValueError(kind)


def module_tab(m):
    p = m["prefix"]
    pnl_cari = comp("javax.swing.JPanel", f"pnlCari{p}",
                    layout=("flow", "LEFT"), constraint=("border", "North"),
                    children=[
                        comp("javax.swing.JLabel", f"lblCari{p}",
                             props={"text": ("str", m["searchLabel"])}),
                        comp("javax.swing.JTextField", f"txtCari{p}"),
                        comp("javax.swing.JButton", f"btnCari{p}",
                             props={"text": ("str", "Cari")},
                             events=[f"btnCari{p}ActionPerformed"]),
                        comp("javax.swing.JButton", f"btnSemua{p}",
                             props={"text": ("str", "Tampilkan Semua")},
                             events=[f"btnSemua{p}ActionPerformed"]),
                    ])
    tbl = comp("javax.swing.JTable", f"tbl{p}",
               props={"model": ("table", m["tableCols"])})
    scroll = comp("javax.swing.JScrollPane", f"scroll{p}",
                  layout=("scroll",), constraint=("border", "Center"),
                  children=[tbl])
    form_children = []
    for (label, key, kind, options) in m["formFields"]:
        form_children.append(comp("javax.swing.JLabel", f"lbl{key}{p}",
                                  props={"text": ("str", label)}))
        form_children.append(field_comp(key, p, kind, options))
    pnl_form = comp("javax.swing.JPanel", f"pnlForm{p}",
                    layout=("grid", 0, 2, 5, 5), constraint=("border", "Center"),
                    children=form_children)
    btns = []
    for (teks, nama) in m["buttons"]:
        props = {"text": ("str", teks)}
        if nama == "Simpan":
            props["background"] = ("color", HIJAU_SIMPAN)
            props["foreground"] = ("color", PUTIH)
        btns.append(comp("javax.swing.JButton", f"btn{nama}{p}",
                         props=props,
                         events=[f"btn{nama}{p}ActionPerformed"]))
    pnl_tombol = comp("javax.swing.JPanel", f"pnlTombol{p}",
                      layout=("flow", "CENTER"), constraint=("border", "South"),
                      children=btns)
    pnl_bawah = comp("javax.swing.JPanel", f"pnlBawah{p}",
                     layout=("border",), constraint=("border", "South"),
                     children=[pnl_form, pnl_tombol])
    return comp("javax.swing.JPanel", f"pnl{p}",
                layout=("border",), constraint=("tab", m["tab"]),
                children=[pnl_cari, scroll, pnl_bawah])


MODULES = [
    {
        "prefix": "Akseptor", "tab": "Akseptor KB", "model": "AkseptorKB",
        "store": "Akseptor", "searchLabel": "Cari nama:",
        "searchExpr": "r.getNama().toLowerCase().contains(kunci)",
        "tableCols": ["ID", "Nama", "Jenis Kelamin", "Tahun Lahir",
                      "Jenis KB", "BPJS", "Diisi Oleh", "Status"],
        "formFields": [
            ("Nama", "Nama", "text", None),
            ("Jenis Kelamin", "JenisKelamin", "combo", ["L", "P"]),
            ("Tahun Lahir (4 digit)", "TahunLahir", "text", None),
            ("Jenis KB", "JenisKb", "combo",
             ["Pil", "Suntik", "IUD", "Implan", "Kondom"]),
            ("BPJS", "Bpjs", "combo", ["Ya", "Tidak"]),
            ("Diisi Oleh", "DiisiOleh", "ro", None),
            ("Status Data", "Status", "ro", None),
        ],
        "buttons": [("Simpan", "Simpan"), ("Ubah", "Ubah"), ("Hapus", "Hapus"),
                    ("Finalisasi", "Finalisasi"), ("Bersih", "Bersih")],
        "readLines": [
            'String nama = txtNamaAkseptor.getText().trim();',
            'String jenisKelamin = (String) cmbJenisKelaminAkseptor.getSelectedItem();',
            'String tahunLahir = txtTahunLahirAkseptor.getText().trim();',
            'String jenisKb = (String) cmbJenisKbAkseptor.getSelectedItem();',
            'String bpjs = (String) cmbBpjsAkseptor.getSelectedItem();',
        ],
        "required": [("nama", "Nama")],
        "special": ('        if (!DataStore.tahunValid(tahunLahir)) {\n'
                    '            JOptionPane.showMessageDialog(this, "Tahun lahir harus 4 digit angka.");\n'
                    '            return;\n'
                    '        }\n'),
        "addArgs": "nama, jenisKelamin, Integer.parseInt(tahunLahir), jenisKb, bpjs, penggunaLogin.getIdPengguna()",
        "updateArgs": "editAkseptor, nama, jenisKelamin, Integer.parseInt(tahunLahir), jenisKb, bpjs",
        "loadLines": [
            "txtNamaAkseptor.setText(r.getNama());",
            "cmbJenisKelaminAkseptor.setSelectedItem(r.getJenisKelamin());",
            "txtTahunLahirAkseptor.setText(String.valueOf(r.getTahunLahir()));",
            "cmbJenisKbAkseptor.setSelectedItem(r.getJenisKb());",
            "cmbBpjsAkseptor.setSelectedItem(r.getBpjs());",
        ],
        "clearLines": [
            'txtNamaAkseptor.setText("");',
            "cmbJenisKelaminAkseptor.setSelectedIndex(0);",
            'txtTahunLahirAkseptor.setText("");',
            "cmbJenisKbAkseptor.setSelectedIndex(0);",
            "cmbBpjsAkseptor.setSelectedIndex(0);",
        ],
        "rowExprs": ["r.getId()", "r.getNama()", "r.getJenisKelamin()",
                     "r.getTahunLahir()", "r.getJenisKb()", "r.getBpjs()",
                     "store.namaPengguna(r.getDibuatOleh())", "r.getStatusData()"],
    },
    {
        "prefix": "Bkb", "tab": "Sasaran BKB", "model": "SasaranBKB",
        "store": "Bkb", "searchLabel": "Cari nama:",
        "searchExpr": "r.getNama().toLowerCase().contains(kunci)",
        "tableCols": ["ID", "Nama", "Jenis Kelamin", "Tanggal Lahir", "Alamat",
                      "Keterangan", "Nama Ayah", "Nama Ibu", "Diisi Oleh", "Status"],
        "formFields": [
            ("Nama", "Nama", "text", None),
            ("Jenis Kelamin", "JenisKelamin", "combo", ["L", "P"]),
            ("Tanggal Lahir (yyyy-MM-dd)", "TanggalLahir", "text", None),
            ("Alamat", "Alamat", "text", None),
            ("Keterangan", "Keterangan", "text", None),
            ("Nama Ayah", "NamaAyah", "text", None),
            ("Nama Ibu", "NamaIbu", "text", None),
            ("Diisi Oleh", "DiisiOleh", "ro", None),
            ("Status Data", "Status", "ro", None),
        ],
        "buttons": [("Simpan", "Simpan"), ("Ubah", "Ubah"), ("Hapus", "Hapus"),
                    ("Finalisasi", "Finalisasi"), ("Bersih", "Bersih")],
        "readLines": [
            'String nama = txtNamaBkb.getText().trim();',
            'String jenisKelamin = (String) cmbJenisKelaminBkb.getSelectedItem();',
            'String tanggalLahir = txtTanggalLahirBkb.getText().trim();',
            'String alamat = txtAlamatBkb.getText().trim();',
            'String keterangan = txtKeteranganBkb.getText().trim();',
            'String namaAyah = txtNamaAyahBkb.getText().trim();',
            'String namaIbu = txtNamaIbuBkb.getText().trim();',
        ],
        "required": [("nama", "Nama"), ("tanggalLahir", "Tanggal Lahir"),
                     ("alamat", "Alamat")],
        "special": ('        if (!DataStore.tanggalValid(tanggalLahir)) {\n'
                    '            JOptionPane.showMessageDialog(this, "Tanggal lahir harus format yyyy-MM-dd, contoh 2023-05-12.");\n'
                    '            return;\n'
                    '        }\n'),
        "addArgs": "nama, jenisKelamin, tanggalLahir, alamat, keterangan, namaAyah, namaIbu, penggunaLogin.getIdPengguna()",
        "updateArgs": "editBkb, nama, jenisKelamin, tanggalLahir, alamat, keterangan, namaAyah, namaIbu",
        "loadLines": [
            "txtNamaBkb.setText(r.getNama());",
            "cmbJenisKelaminBkb.setSelectedItem(r.getJenisKelamin());",
            "txtTanggalLahirBkb.setText(r.getTanggalLahir());",
            "txtAlamatBkb.setText(r.getAlamat());",
            "txtKeteranganBkb.setText(r.getKeterangan());",
            "txtNamaAyahBkb.setText(r.getNamaAyah());",
            "txtNamaIbuBkb.setText(r.getNamaIbu());",
        ],
        "clearLines": [
            'txtNamaBkb.setText("");',
            "cmbJenisKelaminBkb.setSelectedIndex(0);",
            'txtTanggalLahirBkb.setText("");',
            'txtAlamatBkb.setText("");',
            'txtKeteranganBkb.setText("");',
            'txtNamaAyahBkb.setText("");',
            'txtNamaIbuBkb.setText("");',
        ],
        "rowExprs": ["r.getId()", "r.getNama()", "r.getJenisKelamin()",
                     "r.getTanggalLahir()", "r.getAlamat()", "r.getKeterangan()",
                     "r.getNamaAyah()", "r.getNamaIbu()",
                     "store.namaPengguna(r.getDibuatOleh())", "r.getStatusData()"],
    },
    {
        "prefix": "Bayi", "tab": "Bayi Balita", "model": "BayiBalita",
        "store": "Bayi", "searchLabel": "Cari nama:",
        "searchExpr": "r.getNama().toLowerCase().contains(kunci)",
        "tableCols": ["ID", "NIK", "Nama", "Jenis Kelamin", "Tanggal Lahir",
                      "Usia", "Nama Orang Tua", "Alamat", "Diisi Oleh", "Status"],
        "formFields": [
            ("NIK (16 digit, boleh kosong)", "Nik", "text", None),
            ("Nama", "Nama", "text", None),
            ("Jenis Kelamin", "JenisKelamin", "combo", ["L", "P"]),
            ("Tanggal Lahir (yyyy-MM-dd)", "TanggalLahir", "text", None),
            ("Nama Orang Tua", "NamaOrangTua", "text", None),
            ("Alamat", "Alamat", "text", None),
            ("Diisi Oleh", "DiisiOleh", "ro", None),
            ("Status Data", "Status", "ro", None),
        ],
        "buttons": [("Simpan", "Simpan"), ("Ubah", "Ubah"), ("Hapus", "Hapus"),
                    ("Finalisasi", "Finalisasi"), ("Bersih", "Bersih")],
        "readLines": [
            'String nik = txtNikBayi.getText().trim();',
            'String nama = txtNamaBayi.getText().trim();',
            'String jenisKelamin = (String) cmbJenisKelaminBayi.getSelectedItem();',
            'String tanggalLahir = txtTanggalLahirBayi.getText().trim();',
            'String namaOrangTua = txtNamaOrangTuaBayi.getText().trim();',
            'String alamat = txtAlamatBayi.getText().trim();',
        ],
        "required": [("nama", "Nama"), ("tanggalLahir", "Tanggal Lahir"),
                     ("namaOrangTua", "Nama Orang Tua"), ("alamat", "Alamat")],
        "special": ('        if (!DataStore.nikValid(nik)) {\n'
                    '            JOptionPane.showMessageDialog(this, "NIK harus tepat 16 digit angka, atau dikosongkan.");\n'
                    '            return;\n'
                    '        }\n'
                    '        if (!DataStore.tanggalValid(tanggalLahir)) {\n'
                    '            JOptionPane.showMessageDialog(this, "Tanggal lahir harus format yyyy-MM-dd, contoh 2024-01-15.");\n'
                    '            return;\n'
                    '        }\n'),
        "addArgs": "nik, nama, jenisKelamin, tanggalLahir, namaOrangTua, alamat, penggunaLogin.getIdPengguna()",
        "updateArgs": "editBayi, nik, nama, jenisKelamin, tanggalLahir, namaOrangTua, alamat",
        "loadLines": [
            "txtNikBayi.setText(r.getNik());",
            "txtNamaBayi.setText(r.getNama());",
            "cmbJenisKelaminBayi.setSelectedItem(r.getJenisKelamin());",
            "txtTanggalLahirBayi.setText(r.getTanggalLahir());",
            "txtNamaOrangTuaBayi.setText(r.getNamaOrangTua());",
            "txtAlamatBayi.setText(r.getAlamat());",
        ],
        "clearLines": [
            'txtNikBayi.setText("");',
            'txtNamaBayi.setText("");',
            "cmbJenisKelaminBayi.setSelectedIndex(0);",
            'txtTanggalLahirBayi.setText("");',
            'txtNamaOrangTuaBayi.setText("");',
            'txtAlamatBayi.setText("");',
        ],
        "rowExprs": ["r.getId()", "r.getNik()", "r.getNama()", "r.getJenisKelamin()",
                     "r.getTanggalLahir()", "DataStore.hitungUsia(r.getTanggalLahir())",
                     "r.getNamaOrangTua()", "r.getAlamat()",
                     "store.namaPengguna(r.getDibuatOleh())", "r.getStatusData()"],
    },
    {
        "prefix": "Lansia", "tab": "Data Lansia", "model": "Lansia",
        "store": "Lansia", "searchLabel": "Cari nama:",
        "searchExpr": "r.getNama().toLowerCase().contains(kunci)",
        "tableCols": ["ID", "NIK", "Nama", "Jenis Kelamin", "Tempat Lahir",
                      "Tanggal Lahir", "Usia", "Alamat", "Diisi Oleh", "Status"],
        "formFields": [
            ("NIK (16 digit, boleh kosong)", "Nik", "text", None),
            ("Nama", "Nama", "text", None),
            ("Jenis Kelamin", "JenisKelamin", "combo", ["L", "P"]),
            ("Tempat Lahir", "TempatLahir", "text", None),
            ("Tanggal Lahir (yyyy-MM-dd)", "TanggalLahir", "text", None),
            ("Alamat", "Alamat", "text", None),
            ("Diisi Oleh", "DiisiOleh", "ro", None),
            ("Status Data", "Status", "ro", None),
        ],
        "buttons": [("Simpan", "Simpan"), ("Ubah", "Ubah"), ("Hapus", "Hapus"),
                    ("Finalisasi", "Finalisasi"), ("Bersih", "Bersih")],
        "readLines": [
            'String nik = txtNikLansia.getText().trim();',
            'String nama = txtNamaLansia.getText().trim();',
            'String jenisKelamin = (String) cmbJenisKelaminLansia.getSelectedItem();',
            'String tempatLahir = txtTempatLahirLansia.getText().trim();',
            'String tanggalLahir = txtTanggalLahirLansia.getText().trim();',
            'String alamat = txtAlamatLansia.getText().trim();',
        ],
        "required": [("nama", "Nama"), ("tanggalLahir", "Tanggal Lahir"),
                     ("alamat", "Alamat")],
        "special": ('        if (!DataStore.nikValid(nik)) {\n'
                    '            JOptionPane.showMessageDialog(this, "NIK harus tepat 16 digit angka, atau dikosongkan.");\n'
                    '            return;\n'
                    '        }\n'
                    '        if (!DataStore.tanggalValid(tanggalLahir)) {\n'
                    '            JOptionPane.showMessageDialog(this, "Tanggal lahir harus format yyyy-MM-dd, contoh 1960-01-15.");\n'
                    '            return;\n'
                    '        }\n'),
        "addArgs": "nik, nama, jenisKelamin, tempatLahir, tanggalLahir, alamat, penggunaLogin.getIdPengguna()",
        "updateArgs": "editLansia, nik, nama, jenisKelamin, tempatLahir, tanggalLahir, alamat",
        "loadLines": [
            "txtNikLansia.setText(r.getNik());",
            "txtNamaLansia.setText(r.getNama());",
            "cmbJenisKelaminLansia.setSelectedItem(r.getJenisKelamin());",
            "txtTempatLahirLansia.setText(r.getTempatLahir());",
            "txtTanggalLahirLansia.setText(r.getTanggalLahir());",
            "txtAlamatLansia.setText(r.getAlamat());",
        ],
        "clearLines": [
            'txtNikLansia.setText("");',
            'txtNamaLansia.setText("");',
            "cmbJenisKelaminLansia.setSelectedIndex(0);",
            'txtTempatLahirLansia.setText("");',
            'txtTanggalLahirLansia.setText("");',
            'txtAlamatLansia.setText("");',
        ],
        "rowExprs": ["r.getId()", "r.getNik()", "r.getNama()", "r.getJenisKelamin()",
                     "r.getTempatLahir()", "r.getTanggalLahir()",
                     "DataStore.hitungUsia(r.getTanggalLahir())", "r.getAlamat()",
                     "store.namaPengguna(r.getDibuatOleh())", "r.getStatusData()"],
    },
    {
        "prefix": "Inovasi", "tab": "Data Inovasi", "model": "Inovasi",
        "store": "Inovasi", "searchLabel": "Cari inovasi:",
        "searchExpr": "r.getInovasi().toLowerCase().contains(kunci)",
        "tableCols": ["ID", "Inovasi", "Latar Belakang", "Tujuan", "Kegiatan",
                      "Keterangan", "Diisi Oleh", "Status"],
        "formFields": [
            ("Inovasi", "Inovasi", "text", None),
            ("Latar Belakang", "LatarBelakang", "text", None),
            ("Tujuan", "Tujuan", "text", None),
            ("Kegiatan", "Kegiatan", "text", None),
            ("Keterangan", "Keterangan", "text", None),
            ("Diisi Oleh", "DiisiOleh", "ro", None),
            ("Status Data", "Status", "ro", None),
        ],
        "buttons": [("Simpan", "Simpan"), ("Ubah", "Ubah"), ("Hapus", "Hapus"),
                    ("Finalisasi", "Finalisasi"), ("Bersih", "Bersih")],
        "readLines": [
            'String inovasi = txtInovasiInovasi.getText().trim();',
            'String latarBelakang = txtLatarBelakangInovasi.getText().trim();',
            'String tujuan = txtTujuanInovasi.getText().trim();',
            'String kegiatan = txtKegiatanInovasi.getText().trim();',
            'String keterangan = txtKeteranganInovasi.getText().trim();',
        ],
        "required": [("inovasi", "Inovasi")],
        "special": "",
        "addArgs": "inovasi, latarBelakang, tujuan, kegiatan, keterangan, penggunaLogin.getIdPengguna()",
        "updateArgs": "editInovasi, inovasi, latarBelakang, tujuan, kegiatan, keterangan",
        "loadLines": [
            "txtInovasiInovasi.setText(r.getInovasi());",
            "txtLatarBelakangInovasi.setText(r.getLatarBelakang());",
            "txtTujuanInovasi.setText(r.getTujuan());",
            "txtKegiatanInovasi.setText(r.getKegiatan());",
            "txtKeteranganInovasi.setText(r.getKeterangan());",
        ],
        "clearLines": [
            'txtInovasiInovasi.setText("");',
            'txtLatarBelakangInovasi.setText("");',
            'txtTujuanInovasi.setText("");',
            'txtKegiatanInovasi.setText("");',
            'txtKeteranganInovasi.setText("");',
        ],
        "rowExprs": ["r.getId()", "r.getInovasi()", "r.getLatarBelakang()",
                     "r.getTujuan()", "r.getKegiatan()", "r.getKeterangan()",
                     "store.namaPengguna(r.getDibuatOleh())", "r.getStatusData()"],
    },
]

PENGGUNA = {
    "prefix": "Pengguna", "tab": "Kelola Pengguna", "model": "Pengguna",
    "store": "Pengguna", "searchLabel": "Cari username:",
    "searchExpr": ("r.getUsername().toLowerCase().contains(kunci)"
                   " || r.getNama().toLowerCase().contains(kunci)"),
    "tableCols": ["ID", "Username", "Nama", "Peran"],
    "formFields": [
        ("Nama", "Nama", "text", None),
        ("Username", "Username", "text", None),
        ("Kata Sandi (kosongkan bila tidak diubah)", "KataSandi", "pass", None),
        ("Peran", "Peran", "combo", ["Ketua", "Pengurus"]),
    ],
    "buttons": [("Simpan", "Simpan"), ("Ubah", "Ubah"), ("Hapus", "Hapus"),
                ("Bersih", "Bersih")],
}


# ================================================================ handler modul
def module_handlers(m):
    p = m["prefix"]
    s = m["store"]
    model = m["model"]
    out = []
    # --- muat tabel ---
    row = ", ".join(m["rowExprs"])
    out.append(f"    private void muatTabel{p}() {{")
    out.append(f"        DefaultTableModel model = (DefaultTableModel) tbl{p}.getModel();")
    out.append("        model.setRowCount(0);")
    out.append(f'        String kunci = cari{p}.toLowerCase();')
    out.append(f"        for ({model} r : store.semua{s}()) {{")
    out.append(f"            if (!kunci.isEmpty() && !({m['searchExpr']})) {{")
    out.append("                continue;")
    out.append("            }")
    out.append(f"            model.addRow(new Object[]{{{row}}});")
    out.append("        }")
    out.append("    }\n")
    # --- simpan ---
    out.append(f"    private void btnSimpan{p}ActionPerformed(java.awt.event.ActionEvent evt) {{")
    for line in m["readLines"]:
        out.append(f"        {line}")
    for (var, label) in m["required"]:
        out.append(f'        if ({var}.isEmpty()) {{')
        out.append(f'            JOptionPane.showMessageDialog(this, "{label} harus diisi.");')
        out.append("            return;")
        out.append("        }")
    if m["special"]:
        out.append(m["special"].rstrip("\n"))
    out.append(f"        if (edit{p} == -1) {{")
    out.append(f"            store.tambah{s}({m['addArgs']});")
    out.append('            JOptionPane.showMessageDialog(this, "Data tersimpan dengan status Sementara.");')
    out.append("        } else {")
    out.append(f"            store.ubah{s}({m['updateArgs']});")
    out.append('            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");')
    out.append("        }")
    out.append(f"        bersihForm{p}();")
    out.append(f"        muatTabel{p}();")
    out.append("        refreshBeranda();")
    out.append("    }\n")
    # --- ubah (muat ke form) ---
    out.append(f"    private void btnUbah{p}ActionPerformed(java.awt.event.ActionEvent evt) {{")
    out.append(f"        int baris = tbl{p}.getSelectedRow();")
    out.append("        if (baris == -1) {")
    out.append('            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");')
    out.append("            return;")
    out.append("        }")
    out.append(f"        int id = (int) tbl{p}.getValueAt(baris, 0);")
    out.append(f"        {model} r = store.cari{s}(id);")
    out.append("        if (r == null) {")
    out.append("            return;")
    out.append("        }")
    out.append(f"        edit{p} = id;")
    for line in m["loadLines"]:
        out.append(f"        {line}")
    out.append(f"        txtDiisiOleh{p}.setText(store.namaPengguna(r.getDibuatOleh()));")
    out.append(f"        txtStatus{p}.setText(r.getStatusData());")
    out.append("    }\n")
    # --- hapus ---
    out.append(f"    private void btnHapus{p}ActionPerformed(java.awt.event.ActionEvent evt) {{")
    out.append(f"        int baris = tbl{p}.getSelectedRow();")
    out.append("        if (baris == -1) {")
    out.append('            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");')
    out.append("            return;")
    out.append("        }")
    out.append(f"        int id = (int) tbl{p}.getValueAt(baris, 0);")
    out.append('        int jawab = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);')
    out.append("        if (jawab == JOptionPane.YES_OPTION) {")
    out.append(f"            store.hapus{s}(id);")
    out.append(f"            muatTabel{p}();")
    out.append("            refreshBeranda();")
    out.append("        }")
    out.append("    }\n")
    # --- finalisasi ---
    out.append(f"    private void btnFinalisasi{p}ActionPerformed(java.awt.event.ActionEvent evt) {{")
    out.append(f"        int baris = tbl{p}.getSelectedRow();")
    out.append("        if (baris == -1) {")
    out.append('            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");')
    out.append("            return;")
    out.append("        }")
    out.append(f"        int id = (int) tbl{p}.getValueAt(baris, 0);")
    out.append(f"        store.finalisasi{s}(id);")
    out.append('        JOptionPane.showMessageDialog(this, "Data sudah difinalisasi (status Final).");')
    out.append(f"        muatTabel{p}();")
    out.append("        refreshBeranda();")
    out.append("    }\n")
    # --- bersih ---
    out.append(f"    private void bersihForm{p}() {{")
    out.append(f"        edit{p} = -1;")
    for line in m["clearLines"]:
        out.append(f"        {line}")
    out.append(f'        txtDiisiOleh{p}.setText(penggunaLogin.getUsername());')
    out.append(f'        txtStatus{p}.setText("Sementara");')
    out.append("    }\n")
    out.append(f"    private void btnBersih{p}ActionPerformed(java.awt.event.ActionEvent evt) {{")
    out.append(f"        bersihForm{p}();")
    out.append("    }\n")
    # --- cari ---
    out.append(f"    private void btnCari{p}ActionPerformed(java.awt.event.ActionEvent evt) {{")
    out.append(f"        cari{p} = txtCari{p}.getText().trim();")
    out.append(f"        muatTabel{p}();")
    out.append("    }\n")
    out.append(f"    private void btnSemua{p}ActionPerformed(java.awt.event.ActionEvent evt) {{")
    out.append(f'        cari{p} = "";')
    out.append(f'        txtCari{p}.setText("");')
    out.append(f"        muatTabel{p}();")
    out.append("    }\n")
    return "\n".join(out)


def pengguna_handlers():
    out = []
    out.append("    private void muatTabelPengguna() {")
    out.append("        DefaultTableModel model = (DefaultTableModel) tblPengguna.getModel();")
    out.append("        model.setRowCount(0);")
    out.append('        String kunci = cariPengguna.toLowerCase();')
    out.append("        for (Pengguna r : store.semuaPengguna()) {")
    out.append("            if (!kunci.isEmpty() && !(r.getUsername().toLowerCase().contains(kunci) || r.getNama().toLowerCase().contains(kunci))) {")
    out.append("                continue;")
    out.append("            }")
    out.append("            model.addRow(new Object[]{r.getIdPengguna(), r.getUsername(), r.getNama(), r.getPeran()});")
    out.append("        }")
    out.append("    }\n")
    out.append("    private void btnSimpanPenggunaActionPerformed(java.awt.event.ActionEvent evt) {")
    out.append('        String nama = txtNamaPengguna.getText().trim();')
    out.append('        String username = txtUsernamePengguna.getText().trim();')
    out.append('        String password = new String(txtKataSandiPengguna.getPassword());')
    out.append('        String peran = (String) cmbPeranPengguna.getSelectedItem();')
    out.append('        if (nama.isEmpty()) {')
    out.append('            JOptionPane.showMessageDialog(this, "Nama harus diisi.");')
    out.append("            return;")
    out.append("        }")
    out.append('        if (username.isEmpty()) {')
    out.append('            JOptionPane.showMessageDialog(this, "Username harus diisi.");')
    out.append("            return;")
    out.append("        }")
    out.append("        if (editPengguna == -1) {")
    out.append('            if (password.isEmpty()) {')
    out.append('                JOptionPane.showMessageDialog(this, "Kata sandi harus diisi.");')
    out.append("                return;")
    out.append("            }")
    out.append("            if (!store.tambahPengguna(username, password, nama, peran)) {")
    out.append('                JOptionPane.showMessageDialog(this, "Username sudah dipakai.");')
    out.append("                return;")
    out.append("            }")
    out.append('            JOptionPane.showMessageDialog(this, "Akun berhasil ditambah.");')
    out.append("        } else {")
    out.append("            if (!store.ubahPengguna(editPengguna, username, password, nama, peran)) {")
    out.append('                JOptionPane.showMessageDialog(this, "Username sudah dipakai.");')
    out.append("                return;")
    out.append("            }")
    out.append('            JOptionPane.showMessageDialog(this, "Akun berhasil diubah.");')
    out.append("        }")
    out.append("        bersihFormPengguna();")
    out.append("        muatTabelPengguna();")
    out.append("    }\n")
    out.append("    private void btnUbahPenggunaActionPerformed(java.awt.event.ActionEvent evt) {")
    out.append("        int baris = tblPengguna.getSelectedRow();")
    out.append("        if (baris == -1) {")
    out.append('            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");')
    out.append("            return;")
    out.append("        }")
    out.append("        int id = (int) tblPengguna.getValueAt(baris, 0);")
    out.append("        Pengguna r = store.cariPengguna(id);")
    out.append("        if (r == null) {")
    out.append("            return;")
    out.append("        }")
    out.append("        editPengguna = id;")
    out.append("        txtNamaPengguna.setText(r.getNama());")
    out.append("        txtUsernamePengguna.setText(r.getUsername());")
    out.append('        txtKataSandiPengguna.setText("");')
    out.append("        cmbPeranPengguna.setSelectedItem(r.getPeran());")
    out.append("    }\n")
    out.append("    private void btnHapusPenggunaActionPerformed(java.awt.event.ActionEvent evt) {")
    out.append("        int baris = tblPengguna.getSelectedRow();")
    out.append("        if (baris == -1) {")
    out.append('            JOptionPane.showMessageDialog(this, "Pilih dulu data pada tabel.");')
    out.append("            return;")
    out.append("        }")
    out.append("        int id = (int) tblPengguna.getValueAt(baris, 0);")
    out.append("        if (id == penggunaLogin.getIdPengguna()) {")
    out.append('            JOptionPane.showMessageDialog(this, "Akun sendiri tidak boleh dihapus.");')
    out.append("            return;")
    out.append("        }")
    out.append('        int jawab = JOptionPane.showConfirmDialog(this, "Hapus akun ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);')
    out.append("        if (jawab == JOptionPane.YES_OPTION) {")
    out.append("            store.hapusPengguna(id);")
    out.append("            muatTabelPengguna();")
    out.append("        }")
    out.append("    }\n")
    out.append("    private void bersihFormPengguna() {")
    out.append("        editPengguna = -1;")
    out.append('        txtNamaPengguna.setText("");')
    out.append('        txtUsernamePengguna.setText("");')
    out.append('        txtKataSandiPengguna.setText("");')
    out.append("        cmbPeranPengguna.setSelectedIndex(0);")
    out.append("    }\n")
    out.append("    private void btnBersihPenggunaActionPerformed(java.awt.event.ActionEvent evt) {")
    out.append("        bersihFormPengguna();")
    out.append("    }\n")
    out.append("    private void btnCariPenggunaActionPerformed(java.awt.event.ActionEvent evt) {")
    out.append("        cariPengguna = txtCariPengguna.getText().trim();")
    out.append("        muatTabelPengguna();")
    out.append("    }\n")
    out.append("    private void btnSemuaPenggunaActionPerformed(java.awt.event.ActionEvent evt) {")
    out.append('        cariPengguna = "";')
    out.append('        txtCariPengguna.setText("");')
    out.append("        muatTabelPengguna();")
    out.append("    }\n")
    return "\n".join(out)


# ================================================================ LoginFrame
def build_login():
    pnl_judul = comp("javax.swing.JPanel", "pnlJudul",
                     props={"background": ("color", BIRU_HEADER)},
                     layout=("grid", 2, 1, 0, 5), constraint=("border", "North"),
                     children=[
                         comp("javax.swing.JLabel", "lblJudul",
                              props={"text": ("str", "Sistem Informasi Administrasi Pokja IV PKK"),
                                     "font": ("font", ("Segoe UI", 16, 1)),
                                     "foreground": ("color", PUTIH),
                                     "horizontalAlignment": ("align", "CENTER")}),
                         comp("javax.swing.JLabel", "lblSub",
                              props={"text": ("str", "Desa Tinggar - Login"),
                                     "foreground": ("color", PUTIH),
                                     "horizontalAlignment": ("align", "CENTER")}),
                     ])
    pnl_form = comp("javax.swing.JPanel", "pnlForm",
                    layout=("grid", 0, 2, 5, 10), constraint=("border", "Center"),
                    children=[
                        comp("javax.swing.JLabel", "lblUsername",
                             props={"text": ("str", "Nama Pengguna")}),
                        comp("javax.swing.JTextField", "txtUsername"),
                        comp("javax.swing.JLabel", "lblPassword",
                             props={"text": ("str", "Kata Sandi")}),
                        comp("javax.swing.JPasswordField", "txtPassword"),
                    ])
    pnl_tombol = comp("javax.swing.JPanel", "pnlTombol",
                      layout=("flow", "CENTER"), constraint=("border", "South"),
                      children=[
                          comp("javax.swing.JButton", "btnLogin",
                               props={"text": ("str", "Login"),
                                      "background": ("color", HIJAU_SIMPAN),
                                      "foreground": ("color", PUTIH)},
                               events=["btnLoginActionPerformed"]),
                      ])
    children = [pnl_judul, pnl_form, pnl_tombol]
    custom = {
        "constructor": (
            "    public LoginFrame() {\n"
            "        initComponents();\n"
            "    }\n"
        ),
        "methods": (
            "    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {\n"
            "        String username = txtUsername.getText().trim();\n"
            "        String password = new String(txtPassword.getPassword());\n"
            "        if (username.isEmpty() || password.isEmpty()) {\n"
            "            JOptionPane.showMessageDialog(this, \"Nama pengguna dan kata sandi harus diisi.\");\n"
            "            return;\n"
            "        }\n"
            "        Pengguna pengguna = DataStore.getInstance().login(username, password);\n"
            "        if (pengguna == null) {\n"
            "            JOptionPane.showMessageDialog(this, \"Nama pengguna atau kata sandi salah.\");\n"
            "            return;\n"
            "        }\n"
            "        new DashboardFrame(pengguna).setVisible(true);\n"
            "        dispose();\n"
            "    }\n"
        ),
    }
    title = "Login - Sistem Informasi Administrasi Pokja IV PKK"
    form = form_file(title, children, ("border",), preferred_size=(520, 280))
    java = java_file("com.mycompany.pokjaiv.ui", "LoginFrame", title,
                     children, ("border",), custom,
                     imports=["com.mycompany.pokjaiv.data.DataStore",
                              "com.mycompany.pokjaiv.model.Pengguna"],
                     preferred_size=(520, 280))
    return form, java


# ================================================================ DashboardFrame
def build_dashboard():
    pnl_judul_teks = comp("javax.swing.JPanel", "pnlJudulTeks",
                          props={"background": ("color", BIRU_HEADER)},
                          layout=("grid", 2, 1, 0, 0), constraint=("border", "Center"),
                          children=[
                              comp("javax.swing.JLabel", "lblJudul",
                                   props={"text": ("str", "Dashboard Pokja IV PKK"),
                                          "font": ("font", ("Segoe UI", 16, 1)),
                                          "foreground": ("color", PUTIH)}),
                              comp("javax.swing.JLabel", "lblSubJudul",
                                   props={"text": ("str", "Sistem Informasi Administrasi Pokja IV PKK Desa Tinggar"),
                                          "font": ("font", ("Segoe UI", 12, 0)),
                                          "foreground": ("color", PUTIH)}),
                          ])
    pnl_header = comp("javax.swing.JPanel", "pnlHeader",
                      props={"background": ("color", BIRU_HEADER)},
                      layout=("border",), constraint=("border", "North"),
                      children=[
                          pnl_judul_teks,
                          comp("javax.swing.JButton", "btnLogout",
                               props={"text": ("str", "Logout"),
                                      "background": ("color", MERAH_LOGOUT),
                                      "foreground": ("color", PUTIH)},
                               constraint=("border", "East"),
                               events=["btnLogoutActionPerformed"]),
                      ])
    beranda_labels = [
        ("lblRingkasanJudul", "Ringkasan Data", ("font", ("Segoe UI", 14, 1))),
        ("lblJmlAkseptor", "Akseptor KB: - data", None),
        ("lblJmlBkb", "Sasaran BKB: - data", None),
        ("lblJmlBayi", "Bayi Balita Posyandu: - data", None),
        ("lblJmlLansia", "Data Lansia: - data", None),
        ("lblJmlInovasi", "Data Inovasi: - data", None),
        ("lblMenunggu", "Menunggu finalisasi Ketua: - data berstatus Sementara.", None),
    ]
    beranda_children = []
    for (name, teks, font) in beranda_labels:
        props = {"text": ("str", teks)}
        if font is not None:
            props["font"] = font
        beranda_children.append(comp("javax.swing.JLabel", name, props=props))
    pnl_ringkasan = comp("javax.swing.JPanel", "pnlRingkasan",
                         layout=("grid", 0, 1, 5, 5), constraint=("border", "North"),
                         children=beranda_children)
    pnl_beranda = comp("javax.swing.JPanel", "pnlBeranda",
                       layout=("border",), constraint=("tab", "Beranda"),
                       children=[pnl_ringkasan])
    tabs = [pnl_beranda]
    for m in MODULES:
        tabs.append(module_tab(m))
    tabs.append(module_tab({**PENGGUNA, "formFields": PENGGUNA["formFields"],
                            "buttons": PENGGUNA["buttons"]}))
    tabbed = comp("javax.swing.JTabbedPane", "tabbedPane",
                  layout=("tabs",), constraint=("border", "Center"),
                  children=tabs)
    children = [pnl_header, tabbed]

    members = (
        "    private final DataStore store = DataStore.getInstance();\n"
        "    private Pengguna penggunaLogin;\n"
        "    private int editAkseptor = -1;\n"
        "    private int editBkb = -1;\n"
        "    private int editBayi = -1;\n"
        "    private int editLansia = -1;\n"
        "    private int editInovasi = -1;\n"
        "    private int editPengguna = -1;\n"
        '    private String cariAkseptor = "";\n'
        '    private String cariBkb = "";\n'
        '    private String cariBayi = "";\n'
        '    private String cariLansia = "";\n'
        '    private String cariInovasi = "";\n'
        '    private String cariPengguna = "";\n'
    )
    ctor = (
        "    public DashboardFrame(Pengguna penggunaLogin) {\n"
        "        this.penggunaLogin = penggunaLogin;\n"
        "        initComponents();\n"
        "        aturLebarKolom();\n"
        "        aturHakAkses();\n"
        "        muatSemuaTabel();\n"
        "        refreshBeranda();\n"
        "    }\n"
    )
    methods = []
    methods.append(
        "    private void aturHakAkses() {\n"
        "        lblJudul.setText(\"Dashboard Pokja IV PKK \\u2014 \" + penggunaLogin.getPeran() + \" (\" + penggunaLogin.getUsername() + \")\");\n"
        "        if (!penggunaLogin.isKetua()) {\n"
        "            tabbedPane.remove(pnlPengguna);\n"
        "            btnHapusAkseptor.setVisible(false);\n"
        "            btnFinalisasiAkseptor.setVisible(false);\n"
        "            btnHapusBkb.setVisible(false);\n"
        "            btnFinalisasiBkb.setVisible(false);\n"
        "            btnHapusBayi.setVisible(false);\n"
        "            btnFinalisasiBayi.setVisible(false);\n"
        "            btnHapusLansia.setVisible(false);\n"
        "            btnFinalisasiLansia.setVisible(false);\n"
        "            btnHapusInovasi.setVisible(false);\n"
        "            btnFinalisasiInovasi.setVisible(false);\n"
        "        }\n"
        "    }\n"
    )
    methods.append(
        "    private void muatSemuaTabel() {\n"
        "        muatTabelAkseptor();\n"
        "        muatTabelBkb();\n"
        "        muatTabelBayi();\n"
        "        muatTabelLansia();\n"
        "        muatTabelInovasi();\n"
        "        muatTabelPengguna();\n"
        "        bersihFormAkseptor();\n"
        "        bersihFormBkb();\n"
        "        bersihFormBayi();\n"
        "        bersihFormLansia();\n"
        "        bersihFormInovasi();\n"
        "        bersihFormPengguna();\n"
        "    }\n"
    )
    methods.append(
        "    private void refreshBeranda() {\n"
        "        lblJmlAkseptor.setText(\"Akseptor KB: \" + store.semuaAkseptor().size() + \" data\");\n"
        "        lblJmlBkb.setText(\"Sasaran BKB: \" + store.semuaBkb().size() + \" data\");\n"
        "        lblJmlBayi.setText(\"Bayi Balita Posyandu: \" + store.semuaBayi().size() + \" data\");\n"
        "        lblJmlLansia.setText(\"Data Lansia: \" + store.semuaLansia().size() + \" data\");\n"
        "        lblJmlInovasi.setText(\"Data Inovasi: \" + store.semuaInovasi().size() + \" data\");\n"
        "        lblMenunggu.setText(\"Menunggu finalisasi Ketua: \" + store.jumlahSementara() + \" data berstatus Sementara.\");\n"
        "    }\n"
    )
    methods.append(
        "    private void aturLebarKolom() {\n"
        "        aturKolom(tblAkseptor, 0, 40);\n"
        "        aturKolom(tblAkseptor, 6, 90);\n"
        "        aturKolom(tblAkseptor, 7, 90);\n"
        "        aturKolom(tblBkb, 0, 40);\n"
        "        aturKolom(tblBkb, 8, 90);\n"
        "        aturKolom(tblBkb, 9, 90);\n"
        "        aturKolom(tblBayi, 0, 40);\n"
        "        aturKolom(tblBayi, 8, 90);\n"
        "        aturKolom(tblBayi, 9, 90);\n"
        "        aturKolom(tblLansia, 0, 40);\n"
        "        aturKolom(tblLansia, 8, 90);\n"
        "        aturKolom(tblLansia, 9, 90);\n"
        "        aturKolom(tblInovasi, 0, 40);\n"
        "        aturKolom(tblInovasi, 6, 90);\n"
        "        aturKolom(tblInovasi, 7, 90);\n"
        "        aturKolom(tblPengguna, 0, 40);\n"
        "    }\n"
        "    private void aturKolom(JTable tabel, int kolom, int lebar) {\n"
        "        tabel.getColumnModel().getColumn(kolom).setPreferredWidth(lebar);\n"
        "    }\n"
    )
    methods.append(
        "    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {\n"
        "        new LoginFrame().setVisible(true);\n"
        "        dispose();\n"
        "    }\n"
    )
    for m in MODULES:
        methods.append(module_handlers(m))
    methods.append(pengguna_handlers())
    custom = {"constructor": ctor, "methods": "\n".join(methods)}
    title = "Dashboard Pokja IV PKK"
    form = form_file(title, children, ("border",), preferred_size=(1020, 680))
    java = java_file("com.mycompany.pokjaiv.ui", "DashboardFrame", title,
                     children, ("border",), custom, extra_members=members,
                     preferred_size=(1020, 680),
                     imports=["com.mycompany.pokjaiv.data.DataStore",
                              "javax.swing.JTable",
                              "com.mycompany.pokjaiv.model.AkseptorKB",
                              "com.mycompany.pokjaiv.model.BayiBalita",
                              "com.mycompany.pokjaiv.model.Inovasi",
                              "com.mycompany.pokjaiv.model.Lansia",
                              "com.mycompany.pokjaiv.model.Pengguna",
                              "com.mycompany.pokjaiv.model.SasaranBKB"])
    return form, java


# ================================================================ main
if __name__ == "__main__":
    os.makedirs(OUT, exist_ok=True)
    login_form, login_java = build_login()
    dash_form, dash_java = build_dashboard()
    open(os.path.join(OUT, "LoginFrame.form"), "w").write(login_form)
    open(os.path.join(OUT, "LoginFrame.java"), "w").write(login_java)
    open(os.path.join(OUT, "DashboardFrame.form"), "w").write(dash_form)
    open(os.path.join(OUT, "DashboardFrame.java"), "w").write(dash_java)
    print("LoginFrame.form:", len(login_form), "bytes")
    print("LoginFrame.java:", len(login_java), "bytes")
    print("DashboardFrame.form:", len(dash_form), "bytes")
    print("DashboardFrame.java:", len(dash_java), "bytes")
