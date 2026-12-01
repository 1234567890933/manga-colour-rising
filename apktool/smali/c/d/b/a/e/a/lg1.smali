.class public final Lc/d/b/a/e/a/lg1;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Lc/d/b/a/e/a/ds2;

.field public b:Lc/d/b/a/e/a/hs2;

.field public c:Ljava/lang/String;

.field public d:Lc/d/b/a/e/a/d2;

.field public e:Z

.field public f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lc/d/b/a/e/a/b5;

.field public i:Lc/d/b/a/e/a/os2;

.field public j:Lc/d/b/a/a/t/a;

.field public k:Lc/d/b/a/a/t/f;

.field public l:Lc/d/b/a/e/a/y;

.field public m:I

.field public n:Lc/d/b/a/e/a/v9;

.field public final o:Lc/d/b/a/e/a/cg1;

.field public p:Z

.field public q:Lc/d/b/a/e/a/m21;

.field public r:Lc/d/b/a/e/a/c0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/lg1;->m:I

    new-instance v0, Lc/d/b/a/e/a/cg1;

    invoke-direct {v0}, Lc/d/b/a/e/a/cg1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/lg1;->o:Lc/d/b/a/e/a/cg1;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/d/b/a/e/a/lg1;->p:Z

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/mg1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/lg1;->c:Ljava/lang/String;

    const-string v1, "ad unit must not be null"

    invoke-static {v0, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/d/b/a/e/a/lg1;->b:Lc/d/b/a/e/a/hs2;

    const-string v1, "ad size must not be null"

    invoke-static {v0, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lc/d/b/a/e/a/lg1;->a:Lc/d/b/a/e/a/ds2;

    const-string v1, "ad request must not be null"

    invoke-static {v0, v1}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lc/d/b/a/e/a/mg1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/mg1;-><init>(Lc/d/b/a/e/a/lg1;)V

    return-object v0
.end method
