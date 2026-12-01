.class public Lb/m/b/p$a;
.super Lb/m/b/z;
.source ""

# interfaces
.implements Lb/p/w;
.implements Lb/a/c;
.implements Lb/a/e/e;
.implements Lb/m/b/g0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/m/b/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lb/m/b/z<",
        "Lb/m/b/p;",
        ">;",
        "Lb/p/w;",
        "Lb/a/c;",
        "Lb/a/e/e;",
        "Lb/m/b/g0;"
    }
.end annotation


# instance fields
.field public final synthetic f:Lb/m/b/p;


# direct methods
.method public constructor <init>(Lb/m/b/p;)V
    .locals 0

    iput-object p1, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-direct {p0, p1}, Lb/m/b/z;-><init>(Lb/m/b/p;)V

    return-void
.end method


# virtual methods
.method public a()Lb/p/d;
    .locals 1

    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    iget-object v0, v0, Lb/m/b/p;->j:Lb/p/h;

    return-object v0
.end method

.method public b()Landroidx/activity/OnBackPressedDispatcher;
    .locals 1

    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    .line 1
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->g:Landroidx/activity/OnBackPressedDispatcher;

    return-object v0
.end method

.method public c(Lb/m/b/c0;Lb/m/b/m;)V
    .locals 0

    iget-object p1, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-virtual {p1}, Lb/m/b/p;->r()V

    return-void
.end method

.method public e(I)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-virtual {v0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public f()Z
    .locals 1

    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public g()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    return-object v0
.end method

.method public h()Landroid/view/LayoutInflater;
    .locals 2

    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    iget-object v1, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-virtual {v0, v1}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    return-object v0
.end method

.method public i()Lb/a/e/d;
    .locals 1

    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    .line 1
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->h:Lb/a/e/d;

    return-object v0
.end method

.method public j()Lb/p/v;
    .locals 1

    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->j()Lb/p/v;

    move-result-object v0

    return-object v0
.end method

.method public k(Lb/m/b/m;)Z
    .locals 0

    iget-object p1, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public l()V
    .locals 1

    iget-object v0, p0, Lb/m/b/p$a;->f:Lb/m/b/p;

    invoke-virtual {v0}, Lb/m/b/p;->s()V

    return-void
.end method
