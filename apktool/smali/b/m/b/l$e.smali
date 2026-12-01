.class public Lb/m/b/l$e;
.super Lb/m/b/v;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/m/b/l;->c()Lb/m/b/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/m/b/v;

.field public final synthetic b:Lb/m/b/l;


# direct methods
.method public constructor <init>(Lb/m/b/l;Lb/m/b/v;)V
    .locals 0

    iput-object p1, p0, Lb/m/b/l$e;->b:Lb/m/b/l;

    iput-object p2, p0, Lb/m/b/l$e;->a:Lb/m/b/v;

    invoke-direct {p0}, Lb/m/b/v;-><init>()V

    return-void
.end method


# virtual methods
.method public e(I)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lb/m/b/l$e;->a:Lb/m/b/v;

    invoke-virtual {v0}, Lb/m/b/v;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lb/m/b/l$e;->a:Lb/m/b/v;

    invoke-virtual {v0, p1}, Lb/m/b/v;->e(I)Landroid/view/View;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Lb/m/b/l$e;->b:Lb/m/b/l;

    .line 1
    iget-object v0, v0, Lb/m/b/l;->f0:Landroid/app/Dialog;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object p1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public f()Z
    .locals 1

    iget-object v0, p0, Lb/m/b/l$e;->a:Lb/m/b/v;

    invoke-virtual {v0}, Lb/m/b/v;->f()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lb/m/b/l$e;->b:Lb/m/b/l;

    .line 1
    iget-boolean v0, v0, Lb/m/b/l;->j0:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method
