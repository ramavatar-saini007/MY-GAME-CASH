package D;

import G.AbstractC0066n;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: renamed from: D.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC0039c extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnCancelListener f115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Dialog f116c;

    public static DialogFragmentC0039c a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC0039c dialogFragmentC0039c = new DialogFragmentC0039c();
        Dialog dialog2 = (Dialog) AbstractC0066n.j(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC0039c.f114a = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC0039c.f115b = onCancelListener;
        }
        return dialogFragmentC0039c;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f115b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f114a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f116c == null) {
            this.f116c = new AlertDialog.Builder((Context) AbstractC0066n.i(getActivity())).create();
        }
        return this.f116c;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
