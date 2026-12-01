.class public final synthetic Lc/d/b/a/f/b/c1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/f/b/j3;


# static fields
.field public static final a:Lc/d/b/a/f/b/j3;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/f/b/c1;

    invoke-direct {v0}, Lc/d/b/a/f/b/c1;-><init>()V

    sput-object v0, Lc/d/b/a/f/b/c1;->a:Lc/d/b/a/f/b/j3;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lc/d/b/a/f/b/r;->a:Ljava/util/List;

    sget-object v0, Lc/d/b/a/e/d/sa;->c:Lc/d/b/a/e/d/sa;

    invoke-virtual {v0}, Lc/d/b/a/e/d/sa;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/va;

    invoke-interface {v0}, Lc/d/b/a/e/d/va;->zza()J

    move-result-wide v0

    long-to-int v0, v0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method
