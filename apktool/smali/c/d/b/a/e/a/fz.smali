.class public Lc/d/b/a/e/a/fz;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Lc/d/b/a/e/a/v00;

.field public final b:Landroid/view/View;

.field public final c:Lc/d/b/a/e/a/xf1;

.field public final d:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Landroid/view/View;Lc/d/b/a/e/a/ir;Lc/d/b/a/e/a/v00;Lc/d/b/a/e/a/xf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/fz;->b:Landroid/view/View;

    iput-object p2, p0, Lc/d/b/a/e/a/fz;->d:Lc/d/b/a/e/a/ir;

    iput-object p3, p0, Lc/d/b/a/e/a/fz;->a:Lc/d/b/a/e/a/v00;

    iput-object p4, p0, Lc/d/b/a/e/a/fz;->c:Lc/d/b/a/e/a/xf1;

    return-void
.end method


# virtual methods
.method public a(Ljava/util/Set;)Lc/d/b/a/e/a/c60;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lc/d/b/a/e/a/la0<",
            "Lc/d/b/a/e/a/e60;",
            ">;>;)",
            "Lc/d/b/a/e/a/c60;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/c60;

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/c60;-><init>(Ljava/util/Set;)V

    return-object v0
.end method
