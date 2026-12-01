.class public Lb/a0/y/s/i$b;
.super Lb/s/j;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/a0/y/s/i;-><init>(Lb/s/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>(Lb/a0/y/s/i;Lb/s/f;)V
    .locals 0

    invoke-direct {p0, p2}, Lb/s/j;-><init>(Lb/s/f;)V

    return-void
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    const-string v0, "DELETE FROM SystemIdInfo where work_spec_id=?"

    return-object v0
.end method
