.class public abstract Lc/d/b/a/b/i/l;
.super Lc/d/b/a/b/i/u;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/b/i/u<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:I

.field public final e:Landroid/os/Bundle;

.field public final synthetic f:Lc/d/b/a/b/i/b;


# direct methods
.method public constructor <init>(Lc/d/b/a/b/i/b;ILandroid/os/Bundle;)V
    .locals 1

    iput-object p1, p0, Lc/d/b/a/b/i/l;->f:Lc/d/b/a/b/i/b;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {p0, p1, v0}, Lc/d/b/a/b/i/u;-><init>(Lc/d/b/a/b/i/b;Ljava/lang/Object;)V

    iput p2, p0, Lc/d/b/a/b/i/l;->d:I

    iput-object p3, p0, Lc/d/b/a/b/i/l;->e:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 2

    iget p1, p0, Lc/d/b/a/b/i/l;->d:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p1, :cond_1

    invoke-virtual {p0}, Lc/d/b/a/b/i/l;->d()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/b/i/l;->f:Lc/d/b/a/b/i/b;

    .line 1
    invoke-virtual {p1, v0, v1}, Lc/d/b/a/b/i/b;->o(ILandroid/os/IInterface;)V

    .line 2
    new-instance p1, Lc/d/b/a/b/b;

    const/16 v0, 0x8

    invoke-direct {p1, v0, v1}, Lc/d/b/a/b/b;-><init>(ILandroid/app/PendingIntent;)V

    :goto_0
    invoke-virtual {p0, p1}, Lc/d/b/a/b/i/l;->e(Lc/d/b/a/b/b;)V

    :cond_0
    return-void

    :cond_1
    iget-object p1, p0, Lc/d/b/a/b/i/l;->f:Lc/d/b/a/b/i/b;

    .line 3
    invoke-virtual {p1, v0, v1}, Lc/d/b/a/b/i/b;->o(ILandroid/os/IInterface;)V

    .line 4
    iget-object p1, p0, Lc/d/b/a/b/i/l;->e:Landroid/os/Bundle;

    if-eqz p1, :cond_2

    const-string v0, "pendingIntent"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Landroid/app/PendingIntent;

    :cond_2
    new-instance p1, Lc/d/b/a/b/b;

    iget v0, p0, Lc/d/b/a/b/i/l;->d:I

    invoke-direct {p1, v0, v1}, Lc/d/b/a/b/b;-><init>(ILandroid/app/PendingIntent;)V

    goto :goto_0
.end method

.method public abstract d()Z
.end method

.method public abstract e(Lc/d/b/a/b/b;)V
.end method
