.class public Lb/m/b/w0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/t/c;
.implements Lb/p/w;


# instance fields
.field public final b:Lb/p/v;

.field public c:Lb/p/h;

.field public d:Lb/t/b;


# direct methods
.method public constructor <init>(Lb/m/b/m;Lb/p/v;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput-object p1, p0, Lb/m/b/w0;->c:Lb/p/h;

    iput-object p1, p0, Lb/m/b/w0;->d:Lb/t/b;

    iput-object p2, p0, Lb/m/b/w0;->b:Lb/p/v;

    return-void
.end method


# virtual methods
.method public a()Lb/p/d;
    .locals 1

    invoke-virtual {p0}, Lb/m/b/w0;->e()V

    iget-object v0, p0, Lb/m/b/w0;->c:Lb/p/h;

    return-object v0
.end method

.method public c(Lb/p/d$a;)V
    .locals 2

    iget-object v0, p0, Lb/m/b/w0;->c:Lb/p/h;

    const-string v1, "handleLifecycleEvent"

    .line 1
    invoke-virtual {v0, v1}, Lb/p/h;->c(Ljava/lang/String;)V

    invoke-virtual {p1}, Lb/p/d$a;->d()Lb/p/d$b;

    move-result-object p1

    invoke-virtual {v0, p1}, Lb/p/h;->f(Lb/p/d$b;)V

    return-void
.end method

.method public d()Lb/t/a;
    .locals 1

    invoke-virtual {p0}, Lb/m/b/w0;->e()V

    iget-object v0, p0, Lb/m/b/w0;->d:Lb/t/b;

    .line 1
    iget-object v0, v0, Lb/t/b;->b:Lb/t/a;

    return-object v0
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Lb/m/b/w0;->c:Lb/p/h;

    if-nez v0, :cond_0

    new-instance v0, Lb/p/h;

    invoke-direct {v0, p0}, Lb/p/h;-><init>(Lb/p/g;)V

    iput-object v0, p0, Lb/m/b/w0;->c:Lb/p/h;

    .line 1
    new-instance v0, Lb/t/b;

    invoke-direct {v0, p0}, Lb/t/b;-><init>(Lb/t/c;)V

    .line 2
    iput-object v0, p0, Lb/m/b/w0;->d:Lb/t/b;

    :cond_0
    return-void
.end method

.method public j()Lb/p/v;
    .locals 1

    invoke-virtual {p0}, Lb/m/b/w0;->e()V

    iget-object v0, p0, Lb/m/b/w0;->b:Lb/p/v;

    return-object v0
.end method
