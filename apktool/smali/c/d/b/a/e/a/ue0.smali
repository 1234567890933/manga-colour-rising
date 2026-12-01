.class public final Lc/d/b/a/e/a/ue0;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final h:Lc/d/b/a/e/a/ue0;


# instance fields
.field public final a:Lc/d/b/a/e/a/f6;

.field public final b:Lc/d/b/a/e/a/d6;

.field public final c:Lc/d/b/a/e/a/r6;

.field public final d:Lc/d/b/a/e/a/o6;

.field public final e:Lc/d/b/a/e/a/ca;

.field public final f:Lb/f/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/f/h<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/l6;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Lb/f/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/f/h<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/i6;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/te0;

    invoke-direct {v0}, Lc/d/b/a/e/a/te0;-><init>()V

    new-instance v1, Lc/d/b/a/e/a/ue0;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/ue0;-><init>(Lc/d/b/a/e/a/te0;)V

    sput-object v1, Lc/d/b/a/e/a/ue0;->h:Lc/d/b/a/e/a/ue0;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/te0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lc/d/b/a/e/a/te0;->a:Lc/d/b/a/e/a/f6;

    iput-object v0, p0, Lc/d/b/a/e/a/ue0;->a:Lc/d/b/a/e/a/f6;

    iget-object v0, p1, Lc/d/b/a/e/a/te0;->b:Lc/d/b/a/e/a/d6;

    iput-object v0, p0, Lc/d/b/a/e/a/ue0;->b:Lc/d/b/a/e/a/d6;

    iget-object v0, p1, Lc/d/b/a/e/a/te0;->c:Lc/d/b/a/e/a/r6;

    iput-object v0, p0, Lc/d/b/a/e/a/ue0;->c:Lc/d/b/a/e/a/r6;

    new-instance v0, Lb/f/h;

    iget-object v1, p1, Lc/d/b/a/e/a/te0;->f:Lb/f/h;

    invoke-direct {v0, v1}, Lb/f/h;-><init>(Lb/f/h;)V

    iput-object v0, p0, Lc/d/b/a/e/a/ue0;->f:Lb/f/h;

    new-instance v0, Lb/f/h;

    iget-object v1, p1, Lc/d/b/a/e/a/te0;->g:Lb/f/h;

    invoke-direct {v0, v1}, Lb/f/h;-><init>(Lb/f/h;)V

    iput-object v0, p0, Lc/d/b/a/e/a/ue0;->g:Lb/f/h;

    iget-object v0, p1, Lc/d/b/a/e/a/te0;->d:Lc/d/b/a/e/a/o6;

    iput-object v0, p0, Lc/d/b/a/e/a/ue0;->d:Lc/d/b/a/e/a/o6;

    iget-object p1, p1, Lc/d/b/a/e/a/te0;->e:Lc/d/b/a/e/a/ca;

    iput-object p1, p0, Lc/d/b/a/e/a/ue0;->e:Lc/d/b/a/e/a/ca;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lc/d/b/a/e/a/i6;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/ue0;->g:Lb/f/h;

    const/4 v1, 0x0

    .line 1
    invoke-virtual {v0, p1, v1}, Lb/f/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 2
    check-cast p1, Lc/d/b/a/e/a/i6;

    return-object p1
.end method
