.class public Lb/b/i/w;
.super Lb/b/i/j0;
.source ""


# instance fields
.field public final synthetic k:Lb/b/i/x$d;

.field public final synthetic l:Lb/b/i/x;


# direct methods
.method public constructor <init>(Lb/b/i/x;Landroid/view/View;Lb/b/i/x$d;)V
    .locals 0

    iput-object p1, p0, Lb/b/i/w;->l:Lb/b/i/x;

    iput-object p3, p0, Lb/b/i/w;->k:Lb/b/i/x$d;

    invoke-direct {p0, p2}, Lb/b/i/j0;-><init>(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public b()Lb/b/h/i/p;
    .locals 1

    iget-object v0, p0, Lb/b/i/w;->k:Lb/b/i/x$d;

    return-object v0
.end method

.method public c()Z
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SyntheticAccessor"
        }
    .end annotation

    iget-object v0, p0, Lb/b/i/w;->l:Lb/b/i/x;

    invoke-virtual {v0}, Lb/b/i/x;->getInternalPopup()Lb/b/i/x$f;

    move-result-object v0

    invoke-interface {v0}, Lb/b/i/x$f;->c()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lb/b/i/w;->l:Lb/b/i/x;

    invoke-virtual {v0}, Lb/b/i/x;->b()V

    :cond_0
    const/4 v0, 0x1

    return v0
.end method
