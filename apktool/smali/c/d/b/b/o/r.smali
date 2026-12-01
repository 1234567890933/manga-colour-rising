.class public final Lc/d/b/b/o/r;
.super Lc/d/b/b/o/x;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/b/o/x<",
        "TS;>;"
    }
.end annotation


# instance fields
.field public V:I

.field public W:Lc/d/b/b/o/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/b/o/d<",
            "TS;>;"
        }
    .end annotation
.end field

.field public X:Lc/d/b/b/o/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/b/o/x;-><init>()V

    return-void
.end method


# virtual methods
.method public M(Landroid/os/Bundle;)V
    .locals 1

    invoke-super {p0, p1}, Lb/m/b/m;->M(Landroid/os/Bundle;)V

    if-nez p1, :cond_0

    .line 1
    iget-object p1, p0, Lb/m/b/m;->g:Landroid/os/Bundle;

    :cond_0
    const-string v0, "THEME_RES_ID_KEY"

    .line 2
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lc/d/b/b/o/r;->V:I

    const-string v0, "DATE_SELECTOR_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Lc/d/b/b/o/d;

    iput-object v0, p0, Lc/d/b/b/o/r;->W:Lc/d/b/b/o/d;

    const-string v0, "CALENDAR_CONSTRAINTS_KEY"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lc/d/b/b/o/a;

    iput-object p1, p0, Lc/d/b/b/o/r;->X:Lc/d/b/b/o/a;

    return-void
.end method

.method public P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 9

    new-instance v0, Landroid/view/ContextThemeWrapper;

    invoke-virtual {p0}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    iget v2, p0, Lc/d/b/b/o/r;->V:I

    invoke-direct {v0, v1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    invoke-virtual {p1, v0}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v4

    iget-object v3, p0, Lc/d/b/b/o/r;->W:Lc/d/b/b/o/d;

    iget-object v7, p0, Lc/d/b/b/o/r;->X:Lc/d/b/b/o/a;

    new-instance v8, Lc/d/b/b/o/r$a;

    invoke-direct {v8, p0}, Lc/d/b/b/o/r$a;-><init>(Lc/d/b/b/o/r;)V

    move-object v5, p2

    move-object v6, p3

    invoke-interface/range {v3 .. v8}, Lc/d/b/b/o/d;->s(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;Lc/d/b/b/o/a;Lc/d/b/b/o/w;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public d0(Landroid/os/Bundle;)V
    .locals 2

    iget v0, p0, Lc/d/b/b/o/r;->V:I

    const-string v1, "THEME_RES_ID_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lc/d/b/b/o/r;->W:Lc/d/b/b/o/d;

    const-string v1, "DATE_SELECTOR_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    iget-object v0, p0, Lc/d/b/b/o/r;->X:Lc/d/b/b/o/a;

    const-string v1, "CALENDAR_CONSTRAINTS_KEY"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    return-void
.end method
