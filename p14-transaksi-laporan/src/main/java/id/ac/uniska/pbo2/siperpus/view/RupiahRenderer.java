package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.table.DefaultTableCellRenderer;

/** Menampilkan kolom angka sebagai rupiah (Rp3.000), nilai aslinya tetap angka di TableModel. */
public class RupiahRenderer extends DefaultTableCellRenderer {

    public RupiahRenderer() {
        setHorizontalAlignment(RIGHT);
    }

    @Override
    protected void setValue(Object nilai) {
        setText(nilai instanceof Number angka ? Format.rupiah(angka.longValue()) : "");
    }
}