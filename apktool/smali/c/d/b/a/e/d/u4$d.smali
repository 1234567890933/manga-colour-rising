.class public abstract Lc/d/b/a/e/d/u4$d;
.super Lc/d/b/a/e/d/u4;
.source ""

# interfaces
.implements Lc/d/b/a/e/d/f6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/e/d/u4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lc/d/b/a/e/d/u4$d<",
        "TMessageType;TBuilderType;>;BuilderType:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/d/u4<",
        "TMessageType;TBuilderType;>;",
        "Lc/d/b/a/e/d/f6;"
    }
.end annotation


# instance fields
.field public zzc:Lc/d/b/a/e/d/n4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/d/n4<",
            "Lc/d/b/a/e/d/u4$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lc/d/b/a/e/d/u4;-><init>()V

    .line 1
    sget-object v0, Lc/d/b/a/e/d/n4;->d:Lc/d/b/a/e/d/n4;

    .line 2
    iput-object v0, p0, Lc/d/b/a/e/d/u4$d;->zzc:Lc/d/b/a/e/d/n4;

    return-void
.end method


# virtual methods
.method public final r()Lc/d/b/a/e/d/n4;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/d/n4<",
            "Lc/d/b/a/e/d/u4$c;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/d/u4$d;->zzc:Lc/d/b/a/e/d/n4;

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/d/n4;->b:Z

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/d/n4;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/n4;

    iput-object v0, p0, Lc/d/b/a/e/d/u4$d;->zzc:Lc/d/b/a/e/d/n4;

    :cond_0
    iget-object v0, p0, Lc/d/b/a/e/d/u4$d;->zzc:Lc/d/b/a/e/d/n4;

    return-object v0
.end method
