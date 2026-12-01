.class public Lc/b/a/d;
.super Landroid/content/ContextWrapper;
.source ""


# static fields
.field public static final k:Lc/b/a/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/i<",
            "**>;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lc/b/a/l/u/c0/b;

.field public final b:Lc/b/a/f;

.field public final c:Lc/b/a/p/h/f;

.field public final d:Lc/b/a/b$a;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/b/a/p/d<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lc/b/a/i<",
            "**>;>;"
        }
    .end annotation
.end field

.field public final g:Lc/b/a/l/u/l;

.field public final h:Z

.field public final i:I

.field public j:Lc/b/a/p/e;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/b/a/a;

    invoke-direct {v0}, Lc/b/a/a;-><init>()V

    sput-object v0, Lc/b/a/d;->k:Lc/b/a/i;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lc/b/a/l/u/c0/b;Lc/b/a/f;Lc/b/a/p/h/f;Lc/b/a/b$a;Ljava/util/Map;Ljava/util/List;Lc/b/a/l/u/l;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lc/b/a/l/u/c0/b;",
            "Lc/b/a/f;",
            "Lc/b/a/p/h/f;",
            "Lc/b/a/b$a;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lc/b/a/i<",
            "**>;>;",
            "Ljava/util/List<",
            "Lc/b/a/p/d<",
            "Ljava/lang/Object;",
            ">;>;",
            "Lc/b/a/l/u/l;",
            "ZI)V"
        }
    .end annotation

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lc/b/a/d;->a:Lc/b/a/l/u/c0/b;

    iput-object p3, p0, Lc/b/a/d;->b:Lc/b/a/f;

    iput-object p4, p0, Lc/b/a/d;->c:Lc/b/a/p/h/f;

    iput-object p5, p0, Lc/b/a/d;->d:Lc/b/a/b$a;

    iput-object p7, p0, Lc/b/a/d;->e:Ljava/util/List;

    iput-object p6, p0, Lc/b/a/d;->f:Ljava/util/Map;

    iput-object p8, p0, Lc/b/a/d;->g:Lc/b/a/l/u/l;

    iput-boolean p9, p0, Lc/b/a/d;->h:Z

    iput p10, p0, Lc/b/a/d;->i:I

    return-void
.end method
