.class public Lb/m/b/l;
.super Lb/m/b/m;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public U:Landroid/os/Handler;

.field public V:Ljava/lang/Runnable;

.field public W:Landroid/content/DialogInterface$OnCancelListener;

.field public X:Landroid/content/DialogInterface$OnDismissListener;

.field public Y:I

.field public Z:I

.field public a0:Z

.field public b0:Z

.field public c0:I

.field public d0:Z

.field public e0:Lb/p/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/p/n<",
            "Lb/p/g;",
            ">;"
        }
    .end annotation
.end field

.field public f0:Landroid/app/Dialog;

.field public g0:Z

.field public h0:Z

.field public i0:Z

.field public j0:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lb/m/b/m;-><init>()V

    new-instance v0, Lb/m/b/l$a;

    invoke-direct {v0, p0}, Lb/m/b/l$a;-><init>(Lb/m/b/l;)V

    iput-object v0, p0, Lb/m/b/l;->V:Ljava/lang/Runnable;

    new-instance v0, Lb/m/b/l$b;

    invoke-direct {v0, p0}, Lb/m/b/l$b;-><init>(Lb/m/b/l;)V

    iput-object v0, p0, Lb/m/b/l;->W:Landroid/content/DialogInterface$OnCancelListener;

    new-instance v0, Lb/m/b/l$c;

    invoke-direct {v0, p0}, Lb/m/b/l$c;-><init>(Lb/m/b/l;)V

    iput-object v0, p0, Lb/m/b/l;->X:Landroid/content/DialogInterface$OnDismissListener;

    const/4 v0, 0x0

    iput v0, p0, Lb/m/b/l;->Y:I

    iput v0, p0, Lb/m/b/l;->Z:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lb/m/b/l;->a0:Z

    iput-boolean v1, p0, Lb/m/b/l;->b0:Z

    const/4 v1, -0x1

    iput v1, p0, Lb/m/b/l;->c0:I

    new-instance v1, Lb/m/b/l$d;

    invoke-direct {v1, p0}, Lb/m/b/l$d;-><init>(Lb/m/b/l;)V

    iput-object v1, p0, Lb/m/b/l;->e0:Lb/p/n;

    iput-boolean v0, p0, Lb/m/b/l;->j0:Z

    return-void
.end method


# virtual methods
.method public final A0()Landroid/app/Dialog;
    .locals 3

    .line 1
    iget-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "DialogFragment "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " does not have a Dialog."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public B0(Landroid/app/Dialog;I)V
    .locals 2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v1, 0x2

    if-eq p2, v1, :cond_1

    const/4 v1, 0x3

    if-eq p2, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p2

    if-eqz p2, :cond_1

    const/16 v1, 0x18

    invoke-virtual {p2, v1}, Landroid/view/Window;->addFlags(I)V

    :cond_1
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    :goto_0
    return-void
.end method

.method public C0(Lb/m/b/c0;Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/m/b/l;->h0:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, Lb/m/b/l;->i0:Z

    .line 1
    new-instance v2, Lb/m/b/a;

    invoke-direct {v2, p1}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    .line 2
    invoke-virtual {v2, v0, p0, p2, v1}, Lb/m/b/a;->d(ILb/m/b/m;Ljava/lang/String;I)V

    .line 3
    invoke-virtual {v2}, Lb/m/b/a;->c()I

    return-void
.end method

.method public J(Landroid/content/Context;)V
    .locals 2

    invoke-super {p0, p1}, Lb/m/b/m;->J(Landroid/content/Context;)V

    .line 1
    iget-object p1, p0, Lb/m/b/m;->Q:Lb/p/m;

    .line 2
    iget-object v0, p0, Lb/m/b/l;->e0:Lb/p/n;

    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "observeForever"

    invoke-static {v1}, Landroidx/lifecycle/LiveData;->a(Ljava/lang/String;)V

    new-instance v1, Landroidx/lifecycle/LiveData$b;

    invoke-direct {v1, p1, v0}, Landroidx/lifecycle/LiveData$b;-><init>(Landroidx/lifecycle/LiveData;Lb/p/n;)V

    iget-object p1, p1, Landroidx/lifecycle/LiveData;->b:Lb/c/a/b/b;

    invoke-virtual {p1, v0, v1}, Lb/c/a/b/b;->k(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/LiveData$c;

    instance-of v0, p1, Landroidx/lifecycle/LiveData$LifecycleBoundObserver;

    if-nez v0, :cond_2

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    invoke-virtual {v1, p1}, Landroidx/lifecycle/LiveData$c;->h(Z)V

    .line 4
    :goto_0
    iget-boolean p1, p0, Lb/m/b/l;->i0:Z

    if-nez p1, :cond_1

    const/4 p1, 0x0

    iput-boolean p1, p0, Lb/m/b/l;->h0:Z

    :cond_1
    return-void

    .line 5
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot add the same observer with different lifecycles"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public M(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Lb/m/b/m;->M(Landroid/os/Bundle;)V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lb/m/b/l;->U:Landroid/os/Handler;

    iget v0, p0, Lb/m/b/m;->x:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    iput-boolean v0, p0, Lb/m/b/l;->b0:Z

    if-eqz p1, :cond_1

    const-string v0, "android:style"

    invoke-virtual {p1, v0, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lb/m/b/l;->Y:I

    const-string v0, "android:theme"

    invoke-virtual {p1, v0, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lb/m/b/l;->Z:I

    const-string v0, "android:cancelable"

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lb/m/b/l;->a0:Z

    iget-boolean v0, p0, Lb/m/b/l;->b0:Z

    const-string v1, "android:showsDialog"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lb/m/b/l;->b0:Z

    const/4 v0, -0x1

    const-string v1, "android:backStackId"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result p1

    iput p1, p0, Lb/m/b/l;->c0:I

    :cond_1
    return-void
.end method

.method public R()V
    .locals 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lb/m/b/m;->D:Z

    .line 2
    iget-object v1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz v1, :cond_1

    iput-boolean v0, p0, Lb/m/b/l;->g0:Z

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    iget-object v1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    invoke-virtual {v1}, Landroid/app/Dialog;->dismiss()V

    iget-boolean v1, p0, Lb/m/b/l;->h0:Z

    if-nez v1, :cond_0

    iget-object v1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    invoke-virtual {p0, v1}, Lb/m/b/l;->onDismiss(Landroid/content/DialogInterface;)V

    :cond_0
    iput-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb/m/b/l;->j0:Z

    :cond_1
    return-void
.end method

.method public S()V
    .locals 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lb/m/b/m;->D:Z

    .line 2
    iget-boolean v1, p0, Lb/m/b/l;->i0:Z

    if-nez v1, :cond_0

    iget-boolean v1, p0, Lb/m/b/l;->h0:Z

    if-nez v1, :cond_0

    iput-boolean v0, p0, Lb/m/b/l;->h0:Z

    .line 3
    :cond_0
    iget-object v0, p0, Lb/m/b/m;->Q:Lb/p/m;

    .line 4
    iget-object v1, p0, Lb/m/b/l;->e0:Lb/p/n;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/LiveData;->f(Lb/p/n;)V

    return-void
.end method

.method public T(Landroid/os/Bundle;)Landroid/view/LayoutInflater;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lb/m/b/m;->r()Landroid/view/LayoutInflater;

    move-result-object v0

    .line 2
    iget-boolean v1, p0, Lb/m/b/l;->b0:Z

    const/4 v2, 0x2

    const-string v3, "FragmentManager"

    if-eqz v1, :cond_7

    iget-boolean v4, p0, Lb/m/b/l;->d0:Z

    if-eqz v4, :cond_0

    goto/16 :goto_2

    :cond_0
    if-nez v1, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    iget-boolean v1, p0, Lb/m/b/l;->j0:Z

    if-nez v1, :cond_4

    const/4 v1, 0x0

    const/4 v4, 0x1

    :try_start_0
    iput-boolean v4, p0, Lb/m/b/l;->d0:Z

    invoke-virtual {p0, p1}, Lb/m/b/l;->z0(Landroid/os/Bundle;)Landroid/app/Dialog;

    move-result-object p1

    iput-object p1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    iget-boolean v5, p0, Lb/m/b/l;->b0:Z

    if-eqz v5, :cond_3

    iget v5, p0, Lb/m/b/l;->Y:I

    invoke-virtual {p0, p1, v5}, Lb/m/b/l;->B0(Landroid/app/Dialog;I)V

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object p1

    instance-of v5, p1, Landroid/app/Activity;

    if-eqz v5, :cond_2

    iget-object v5, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    check-cast p1, Landroid/app/Activity;

    invoke-virtual {v5, p1}, Landroid/app/Dialog;->setOwnerActivity(Landroid/app/Activity;)V

    :cond_2
    iget-object p1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    iget-boolean v5, p0, Lb/m/b/l;->a0:Z

    invoke-virtual {p1, v5}, Landroid/app/Dialog;->setCancelable(Z)V

    iget-object p1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    iget-object v5, p0, Lb/m/b/l;->W:Landroid/content/DialogInterface$OnCancelListener;

    invoke-virtual {p1, v5}, Landroid/app/Dialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    iget-object p1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    iget-object v5, p0, Lb/m/b/l;->X:Landroid/content/DialogInterface$OnDismissListener;

    invoke-virtual {p1, v5}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    iput-boolean v4, p0, Lb/m/b/l;->j0:Z

    goto :goto_0

    :cond_3
    const/4 p1, 0x0

    iput-object p1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    iput-boolean v1, p0, Lb/m/b/l;->d0:Z

    goto :goto_1

    :catchall_0
    move-exception p1

    iput-boolean v1, p0, Lb/m/b/l;->d0:Z

    throw p1

    .line 4
    :cond_4
    :goto_1
    invoke-static {v2}, Lb/m/b/c0;->N(I)Z

    move-result p1

    if-eqz p1, :cond_5

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "get layout inflater for DialogFragment "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " from dialog context"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_5
    iget-object p1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz p1, :cond_6

    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    :cond_6
    return-object v0

    :cond_7
    :goto_2
    invoke-static {v2}, Lb/m/b/c0;->N(I)Z

    move-result p1

    if-eqz p1, :cond_9

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "getting layout inflater for DialogFragment "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-boolean v1, p0, Lb/m/b/l;->b0:Z

    if-nez v1, :cond_8

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "mShowsDialog = false: "

    goto :goto_3

    :cond_8
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "mCreatingDialog = true: "

    :goto_3
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_9
    return-object v0
.end method

.method public c()Lb/m/b/v;
    .locals 2

    .line 1
    new-instance v0, Lb/m/b/m$a;

    invoke-direct {v0, p0}, Lb/m/b/m$a;-><init>(Lb/m/b/m;)V

    .line 2
    new-instance v1, Lb/m/b/l$e;

    invoke-direct {v1, p0, v0}, Lb/m/b/l$e;-><init>(Lb/m/b/l;Lb/m/b/v;)V

    return-object v1
.end method

.method public d0(Landroid/os/Bundle;)V
    .locals 3

    iget-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->onSaveInstanceState()Landroid/os/Bundle;

    move-result-object v0

    const/4 v1, 0x0

    const-string v2, "android:dialogShowing"

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const-string v1, "android:savedDialogState"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_0
    iget v0, p0, Lb/m/b/l;->Y:I

    if-eqz v0, :cond_1

    const-string v1, "android:style"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    :cond_1
    iget v0, p0, Lb/m/b/l;->Z:I

    if-eqz v0, :cond_2

    const-string v1, "android:theme"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    :cond_2
    iget-boolean v0, p0, Lb/m/b/l;->a0:Z

    if-nez v0, :cond_3

    const-string v1, "android:cancelable"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_3
    iget-boolean v0, p0, Lb/m/b/l;->b0:Z

    if-nez v0, :cond_4

    const-string v1, "android:showsDialog"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_4
    iget v0, p0, Lb/m/b/l;->c0:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_5

    const-string v1, "android:backStackId"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    :cond_5
    return-void
.end method

.method public e0()V
    .locals 2

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lb/m/b/m;->D:Z

    .line 2
    iget-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, p0, Lb/m/b/l;->g0:Z

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    iget-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f0a025f

    .line 3
    invoke-virtual {v0, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const v1, 0x7f0a0261

    .line 4
    invoke-virtual {v0, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    const v1, 0x7f0a0260

    .line 5
    invoke-virtual {v0, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public f0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lb/m/b/m;->D:Z

    .line 2
    iget-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Dialog;->hide()V

    :cond_0
    return-void
.end method

.method public h0(Landroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lb/m/b/m;->D:Z

    .line 2
    iget-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    const-string v0, "android:savedDialogState"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    invoke-virtual {v0, p1}, Landroid/app/Dialog;->onRestoreInstanceState(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public i0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V
    .locals 0

    invoke-super {p0, p1, p2, p3}, Lb/m/b/m;->i0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V

    iget-object p1, p0, Lb/m/b/m;->F:Landroid/view/View;

    if-nez p1, :cond_0

    iget-object p1, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz p1, :cond_0

    if-eqz p3, :cond_0

    const-string p1, "android:savedDialogState"

    invoke-virtual {p3, p1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    invoke-virtual {p2, p1}, Landroid/app/Dialog;->onRestoreInstanceState(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public onCancel(Landroid/content/DialogInterface;)V
    .locals 0

    return-void
.end method

.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    iget-boolean p1, p0, Lb/m/b/l;->g0:Z

    if-nez p1, :cond_1

    const/4 p1, 0x3

    invoke-static {p1}, Lb/m/b/c0;->N(I)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "onDismiss called for DialogFragment "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "FragmentManager"

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    const/4 p1, 0x1

    invoke-virtual {p0, p1, p1}, Lb/m/b/l;->y0(ZZ)V

    :cond_1
    return-void
.end method

.method public final y0(ZZ)V
    .locals 4

    iget-boolean v0, p0, Lb/m/b/l;->h0:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lb/m/b/l;->h0:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lb/m/b/l;->i0:Z

    iget-object v2, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    invoke-virtual {v2, v3}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    iget-object v2, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    invoke-virtual {v2}, Landroid/app/Dialog;->dismiss()V

    if-nez p2, :cond_2

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p2

    iget-object v2, p0, Lb/m/b/l;->U:Landroid/os/Handler;

    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v2

    if-ne p2, v2, :cond_1

    iget-object p2, p0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    invoke-virtual {p0, p2}, Lb/m/b/l;->onDismiss(Landroid/content/DialogInterface;)V

    goto :goto_0

    :cond_1
    iget-object p2, p0, Lb/m/b/l;->U:Landroid/os/Handler;

    iget-object v2, p0, Lb/m/b/l;->V:Ljava/lang/Runnable;

    invoke-virtual {p2, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    :goto_0
    iput-boolean v0, p0, Lb/m/b/l;->g0:Z

    iget p2, p0, Lb/m/b/l;->c0:I

    if-ltz p2, :cond_4

    invoke-virtual {p0}, Lb/m/b/m;->t()Lb/m/b/c0;

    move-result-object p1

    iget p2, p0, Lb/m/b/l;->c0:I

    if-ltz p2, :cond_3

    .line 1
    new-instance v2, Lb/m/b/c0$m;

    invoke-direct {v2, p1, v3, p2, v0}, Lb/m/b/c0$m;-><init>(Lb/m/b/c0;Ljava/lang/String;II)V

    invoke-virtual {p1, v2, v1}, Lb/m/b/c0;->A(Lb/m/b/c0$l;Z)V

    const/4 p1, -0x1

    .line 2
    iput p1, p0, Lb/m/b/l;->c0:I

    goto :goto_2

    .line 3
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Bad id: "

    invoke-static {v0, p2}, Lc/a/a/a/a;->r(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 4
    :cond_4
    invoke-virtual {p0}, Lb/m/b/m;->t()Lb/m/b/c0;

    move-result-object p2

    .line 5
    new-instance v1, Lb/m/b/a;

    invoke-direct {v1, p2}, Lb/m/b/a;-><init>(Lb/m/b/c0;)V

    .line 6
    iget-object p2, p0, Lb/m/b/m;->s:Lb/m/b/c0;

    if-eqz p2, :cond_6

    iget-object v2, v1, Lb/m/b/a;->p:Lb/m/b/c0;

    if-ne p2, v2, :cond_5

    goto :goto_1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot remove Fragment attached to a different FragmentManager. Fragment "

    invoke-static {p2}, Lc/a/a/a/a;->j(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p0}, Lb/m/b/m;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " is already attached to a FragmentManager."

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 7
    :cond_6
    :goto_1
    new-instance p2, Lb/m/b/k0$a;

    const/4 v2, 0x3

    invoke-direct {p2, v2, p0}, Lb/m/b/k0$a;-><init>(ILb/m/b/m;)V

    invoke-virtual {v1, p2}, Lb/m/b/k0;->b(Lb/m/b/k0$a;)V

    if-eqz p1, :cond_7

    .line 8
    invoke-virtual {v1, v0}, Lb/m/b/a;->g(Z)I

    goto :goto_2

    .line 9
    :cond_7
    invoke-virtual {v1}, Lb/m/b/a;->c()I

    :goto_2
    return-void
.end method

.method public z0(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 2

    const/4 p1, 0x3

    invoke-static {p1}, Lb/m/b/c0;->N(I)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "onCreateDialog called for DialogFragment "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "FragmentManager"

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    new-instance p1, Landroid/app/Dialog;

    invoke-virtual {p0}, Lb/m/b/m;->m0()Landroid/content/Context;

    move-result-object v0

    .line 1
    iget v1, p0, Lb/m/b/l;->Z:I

    .line 2
    invoke-direct {p1, v0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    return-object p1
.end method
