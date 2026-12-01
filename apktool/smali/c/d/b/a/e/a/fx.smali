.class public final Lc/d/b/a/e/a/fx;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lc/d/b/a/e/a/jc;

.field public final c:Ljava/util/concurrent/Executor;

.field public d:Lc/d/b/a/e/a/kx;

.field public final e:Lc/d/b/a/e/a/f8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f8<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lc/d/b/a/e/a/f8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/f8<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc/d/b/a/e/a/jc;Ljava/util/concurrent/Executor;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/cx;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/cx;-><init>(Lc/d/b/a/e/a/fx;)V

    iput-object v0, p0, Lc/d/b/a/e/a/fx;->e:Lc/d/b/a/e/a/f8;

    new-instance v0, Lc/d/b/a/e/a/ex;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/ex;-><init>(Lc/d/b/a/e/a/fx;)V

    iput-object v0, p0, Lc/d/b/a/e/a/fx;->f:Lc/d/b/a/e/a/f8;

    iput-object p1, p0, Lc/d/b/a/e/a/fx;->a:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/e/a/fx;->b:Lc/d/b/a/e/a/jc;

    iput-object p3, p0, Lc/d/b/a/e/a/fx;->c:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public static synthetic b(Lc/d/b/a/e/a/fx;Ljava/util/Map;)Z
    .locals 1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "hashCode"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, Lc/d/b/a/e/a/fx;->a:Ljava/lang/String;

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/kx;)V
    .locals 6

    iget-object v0, p0, Lc/d/b/a/e/a/fx;->b:Lc/d/b/a/e/a/jc;

    iget-object v1, p0, Lc/d/b/a/e/a/fx;->e:Lc/d/b/a/e/a/f8;

    .line 1
    invoke-virtual {v0}, Lc/d/b/a/e/a/jc;->a()V

    iget-object v2, v0, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    new-instance v3, Lc/d/b/a/e/a/hc;

    const-string v4, "/updateActiveView"

    invoke-direct {v3, v4, v1}, Lc/d/b/a/e/a/hc;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    sget-object v1, Lc/d/b/a/e/a/zm;->f:Lc/d/b/a/e/a/dt1;

    invoke-static {v2, v3, v1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v2

    iput-object v2, v0, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    .line 2
    iget-object v0, p0, Lc/d/b/a/e/a/fx;->b:Lc/d/b/a/e/a/jc;

    iget-object v2, p0, Lc/d/b/a/e/a/fx;->f:Lc/d/b/a/e/a/f8;

    .line 3
    invoke-virtual {v0}, Lc/d/b/a/e/a/jc;->a()V

    iget-object v3, v0, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    new-instance v4, Lc/d/b/a/e/a/hc;

    const-string v5, "/untrackActiveViewUnit"

    invoke-direct {v4, v5, v2}, Lc/d/b/a/e/a/hc;-><init>(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-static {v3, v4, v1}, Lc/d/b/a/e/a/hu0;->s(Lc/d/b/a/e/a/ct1;Lc/d/b/a/e/a/is1;Ljava/util/concurrent/Executor;)Lc/d/b/a/e/a/ct1;

    move-result-object v1

    iput-object v1, v0, Lc/d/b/a/e/a/jc;->b:Lc/d/b/a/e/a/ct1;

    .line 4
    iput-object p1, p0, Lc/d/b/a/e/a/fx;->d:Lc/d/b/a/e/a/kx;

    return-void
.end method
